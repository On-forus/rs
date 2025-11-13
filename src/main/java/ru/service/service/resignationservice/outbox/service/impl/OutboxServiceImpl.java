package ru.service.service.resignationservice.outbox.service.impl;

import ru.service.service.resignationservice.outbox.model.OutboxRecord;
import ru.service.service.resignationservice.outbox.model.OutboxType;
import ru.service.service.resignationservice.outbox.repository.OutboxRepository;
import ru.service.service.resignationservice.outbox.service.OutboxRecordProcessor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Component
@RequiredArgsConstructor
public class OutboxServiceImpl {

    private final OutboxRepository outboxRepository;
    private final OutboxRecordProcessor recordProcessor;


    @Transactional
    public void processAll() {
        outboxRepository
                .selectForProcessing()
                .forEach(this::process);
    }

    private void process(OutboxRecord outboxRecord) {
        try {
            recordProcessor.process(outboxRecord);
            outboxRepository.delete(outboxRecord);
            log.info("Process data {}", outboxRecord.getPayload());
        } catch (Exception e) {
            log.error("Error process data {}", e.getMessage());
        }
    }

    public void create(String payload, OutboxType type, String cvuuid) {
        OutboxRecord outboxRecord = new OutboxRecord();
        outboxRecord.setType(type);
        outboxRecord.setPayload(payload);
        outboxRecord.setCvuuid(cvuuid);
        outboxRepository.save(outboxRecord);
    }
}