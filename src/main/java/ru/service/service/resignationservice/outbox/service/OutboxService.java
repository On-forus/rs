package ru.service.service.resignationservice.outbox.service;

import ru.service.service.resignationservice.outbox.model.OutboxRecord;
import ru.service.service.resignationservice.outbox.model.OutboxType;

public interface OutboxService {

    void processAll();

    void process(OutboxRecord outboxRecord);

    void create(String payload, OutboxType type);
}
