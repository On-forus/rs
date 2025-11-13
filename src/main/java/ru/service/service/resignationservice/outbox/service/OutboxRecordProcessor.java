package ru.service.service.resignationservice.outbox.service;

import ru.service.service.resignationservice.outbox.model.OutboxRecord;

public interface OutboxRecordProcessor {
    void process(OutboxRecord outboxRecord);
}
