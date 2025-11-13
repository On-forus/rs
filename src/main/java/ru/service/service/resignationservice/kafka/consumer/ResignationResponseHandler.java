package ru.service.service.resignationservice.kafka.consumer;

import ru.service.jdmik4.core.accounting.BudgetAllocationEvent;
import ru.service.jdmik4.core.profiler.CvUpdatedEvent;
import ru.service.jdmik4.core.security.SecurityCheckEvent;
import ru.service.service.resignationservice.kafka.service.ResignationResponseHandlerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@KafkaListener(topics = "${kafka.topic.internal-resignation-responses.name}")
@Slf4j
@RequiredArgsConstructor
public class ResignationResponseHandler {

    private final ResignationResponseHandlerService responseHandlerService;

    @KafkaHandler
    public void handle(BudgetAllocationEvent event) {

        log.info("Budget allocation event: {}", event);

        responseHandlerService.budgetAllocationEventHandler(event);
    }

    @KafkaHandler
    public void handle(SecurityCheckEvent event) {

        log.info("Security check event: {}", event);

        responseHandlerService.securityCheckEventHandler(event);
    }

    @KafkaHandler
    public void handler(CvUpdatedEvent event) {
        log.info("Profiler service, CV update event {}", event);
        responseHandlerService.profilerServiceHandler(event);
    }

}
