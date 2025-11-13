package ru.service.service.resignationservice.outbox.service.impl;

import ru.service.jdmik4.core.accounting.BudgetAllocationCommand;
import ru.service.jdmik4.core.profiler.CvUpdateCommand;
import ru.service.jdmik4.core.security.SecurityCheckCommand;
import ru.service.service.resignationservice.kafka.producer.CommonKafkaProducerService;
import ru.service.service.resignationservice.kafka.producer.KafkaProducerBean;
import ru.service.service.resignationservice.outbox.model.OutboxRecord;
import ru.service.service.resignationservice.outbox.model.OutboxType;
import ru.service.service.resignationservice.outbox.service.OutboxRecordProcessor;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class OutboxRecordProcessorImpl implements OutboxRecordProcessor {

    private final CommonKafkaProducerService commonKafkaProducerService;
    private final ObjectMapper objectMapper;

    private final Map<String, KafkaProducerBean> producers;

    public void process(OutboxRecord outboxRecord) {

        try {
            OutboxType type = outboxRecord.getType();

            switch (type){
                case ACCOUNTING -> {
                    BudgetAllocationCommand budgetAllocationCommand =
                            objectMapper.readValue(outboxRecord.getPayload(), BudgetAllocationCommand.class);

                    commonKafkaProducerService.allocateBudget(budgetAllocationCommand, outboxRecord.getCvuuid());
                }
                case SECURITY -> {
                    SecurityCheckCommand securityCheckCommand =
                            objectMapper.readValue(outboxRecord.getPayload(), SecurityCheckCommand.class);
                    commonKafkaProducerService.securityCheckStatus(securityCheckCommand, outboxRecord.getCvuuid());
                }
                case PROFILER -> {
                    CvUpdateCommand cvUpdateCommand =
                            objectMapper.readValue(outboxRecord.getPayload(), CvUpdateCommand.class);
                    commonKafkaProducerService.profilerCvUpdateCommand(cvUpdateCommand, outboxRecord.getCvuuid());
                }
            }


        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

    }

}
