package ru.service.service.resignationservice.usecases.service.impl;

import ru.service.jdmik4.core.CvStatus;
import ru.service.jdmik4.core.RequestType;
import ru.service.jdmik4.core.accounting.BudgetAllocationCommand;
import ru.service.jdmik4.core.profiler.CvUpdateCommand;
import ru.service.service.resignationservice.kafka.producer.CommonKafkaProducerService;
import ru.service.service.resignationservice.persistense.entity.Resignation;
import ru.service.service.resignationservice.persistense.repository.ResignationRepository;
import ru.service.service.resignationservice.usecases.dto.ResignationDTO;
import ru.service.service.resignationservice.usecases.dto.ResignationRequestDTO;
import ru.service.service.resignationservice.usecases.dto.ResignationResponseDTO;
import ru.service.service.resignationservice.usecases.error.ResignationNotFoundException;
import ru.service.service.resignationservice.usecases.mapper.ResignationMapper;
import ru.service.service.resignationservice.usecases.service.ResignationService;
import ru.service.service.resignationservice.usecases.service.template.enums.Status;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@Slf4j
@RequiredArgsConstructor
public class ResignationServiceImpl implements ResignationService {

    private final ResignationRepository resignationRepository;
    private final CommonKafkaProducerService commonKafkaProducerService;
    private final ResignationMapper resignationMapper;

    @Override
    @Transactional
    public ResignationResponseDTO createResignationRequest(ResignationRequestDTO request) {

        Resignation resignation = resignationMapper.requestToEntity(request);
        String cvUuid = resignation.getCvUuid().toString();

        saveResignation(resignation, Status.CREATED);

        commonKafkaProducerService.allocateBudget(new BudgetAllocationCommand(
                resignation.getId(),
                RequestType.RESIGNATION,
                request.budget()
        ), cvUuid);

        return resignationMapper.entityToResponse(resignation);
    }

    @Override
    @Transactional
    public ResignationDTO findById(Long id) {
        log.info("Find resignation by id {}", id);
        Resignation resignation = resignationRepository
                .findById(id)
                .orElseThrow(() -> new ResignationNotFoundException("Resignation with id " + id + " not found"));

        return resignationMapper.toDTO(resignation);
    }

    @Override
    @Transactional
    public ResignationDTO updateResignation(ResignationDTO resignationDto, Long id){
//        Resignation resignation = resignationRepository
//                .findById(id)
//                .orElseThrow(() -> new ResignationNotFoundException("Resignation with id " + id + " not found"));
        Resignation updated = resignationMapper.toEntity(resignationDto);



        if (updated.getStatus().equals(Status.SUCCESS)) {
            CvUpdateCommand command = new CvUpdateCommand(
                    updated.getCvUuid().toString(),
                    id,
                    null,
                    null,
                    CvStatus.RESIGNED,
                    RequestType.RESIGNATION
            );

            commonKafkaProducerService.profilerCvUpdateCommand(command, updated.getCvUuid().toString());
        }

        return resignationMapper.toDTO(saveResignation(updated, null));
    }

    @Transactional
    public Resignation saveResignation(Resignation resignation, Status status) {
        if (status != null)
            resignation.setStatus(status);
        log.info("Saving resignation {}, {}", resignation, status);
        return resignationRepository.save(resignation);
    }

}
