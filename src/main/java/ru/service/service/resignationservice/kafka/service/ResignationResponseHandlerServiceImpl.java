package ru.service.service.resignationservice.kafka.service;

import ru.service.jdmik4.core.RequestType;
import ru.service.jdmik4.core.accounting.BudgetAllocationEvent;
import ru.service.jdmik4.core.notifications.NotificationCommand;
import ru.service.jdmik4.core.profiler.CvUpdatedEvent;
import ru.service.jdmik4.core.security.SecurityCheckCommand;
import ru.service.jdmik4.core.security.SecurityCheckEvent;
import ru.service.service.resignationservice.kafka.exception.NonRetryableException;
import ru.service.service.resignationservice.kafka.exception.RetryableException;
import ru.service.service.resignationservice.kafka.producer.CommonKafkaProducerService;
import ru.service.service.resignationservice.persistense.entity.Resignation;
import ru.service.service.resignationservice.usecases.mapper.ResignationMapper;
import ru.service.service.resignationservice.usecases.service.ResignationService;
import ru.service.service.resignationservice.usecases.service.template.enums.Status;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.ResourceAccessException;

@Service
@RequiredArgsConstructor
@Slf4j
public class ResignationResponseHandlerServiceImpl implements ResignationResponseHandlerService {

    private final ResignationMapper resignationMapper;
    private final ResignationService resignationService;
    private final CommonKafkaProducerService kafkaProducerService;

    @Override
    @Transactional
    public void budgetAllocationEventHandler(BudgetAllocationEvent event) {

        try {
            Resignation resignation =
                    resignationMapper.toEntity(resignationService.findById(event.requestId()));
            String cvUuid = resignation.getCvUuid().toString();
            if (resignation.getStatus().equals(Status.BUDGET_ALLOCATED) || resignation.getStatus().equals(Status.BUDGET_FAILED)) {
                return;
            }

            if (event.allocated()) {

                resignationService.saveResignation(resignation, Status.BUDGET_ALLOCATED);

                kafkaProducerService.securityCheckStatus(
                        SecurityCheckCommand.builder()
                                .requestId(event.requestId())
                                .type(RequestType.RESIGNATION)
                                .name(resignation.getName())
                                .surname(resignation.getSurname())
                                .cvUuid(cvUuid)
                                .build(), cvUuid);

                kafkaProducerService.notificationEvent(NotificationCommand.builder()
                        .requestId(resignation.getId())
                        .status(RequestType.RESIGNATION)
                        .message("CV uuid " + cvUuid + ", allocation request status: " + Status.BUDGET_ALLOCATED)
                        .build(), cvUuid);
            } else {

                resignationService.saveResignation(resignation, Status.BUDGET_FAILED);

                kafkaProducerService.notificationEvent(NotificationCommand.builder()
                        .requestId(resignation.getId())
                        .status(RequestType.RESIGNATION)
                        .message("CV uuid " + cvUuid + ", allocation request status: " + Status.BUDGET_FAILED)
                        .build(), cvUuid);
            }
        } catch (ResourceAccessException ex) {
            log.error(ex.getMessage());
            throw new RetryableException(ex.getMessage());
        } catch (Exception ex) {
            log.error(ex.getMessage());
            throw new NonRetryableException(ex);
        }
    }

    @Override
    @Transactional
    public void securityCheckEventHandler(SecurityCheckEvent event) {

        try {
            Resignation resignation =
                    resignationMapper.toEntity(resignationService.findById(event.requestId()));
            String cvUuid = resignation.getCvUuid().toString();
            if (resignation.getStatus().equals(Status.SECURITY_PASSED) || resignation.getStatus().equals(Status.SECURITY_FAILED) || resignation.getStatus().equals(Status.APPROVED)) {
                return;
            }

            if (event.passed()) {

                resignationService.saveResignation(resignation, Status.APPROVED);

                kafkaProducerService.notificationEvent(NotificationCommand.builder()
                        .requestId(resignation.getId())
                        .status(RequestType.RESIGNATION)
                        .message("CV uuid " + resignation.getCvUuid() + ", security check status: " + Status.APPROVED)
                        .build(), cvUuid);

            } else {

                resignationService.saveResignation(resignation, Status.SECURITY_FAILED);

                kafkaProducerService.notificationEvent(NotificationCommand.builder()
                        .requestId(resignation.getId())
                        .status(RequestType.RESIGNATION)
                        .message("CV uuid " + resignation.getCvUuid() + ", security check status: " + Status.SECURITY_FAILED)
                        .build(), cvUuid);
            }
        } catch (ResourceAccessException ex) {
            log.error(ex.getMessage());
            throw new RetryableException(ex.getMessage());
        } catch (Exception ex) {
            log.error(ex.getMessage());
            throw new NonRetryableException(ex);
        }
    }

    @Override
    @Transactional
    public void profilerServiceHandler(CvUpdatedEvent event) {
        Resignation resignation = resignationMapper.toEntity(resignationService.findById(event.requestId()));
        if (resignation.getStatus().equals(Status.FINISHED)) {
            log.warn("Resignation has been finished: {}", resignation.getId());
            return;
        }
        resignationService.saveResignation(resignation, Status.FINISHED);
        kafkaProducerService.notificationEvent(NotificationCommand.builder()
                .requestId(event.requestId())
                .status(RequestType.RESIGNATION)
                .message("Cv uuid " + event.cvUuid() + ", profiler service status: " + Status.FINISHED)
                .build(), event.cvUuid());
    }

}
