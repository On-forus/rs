package ru.service.service.resignationservice.outbox.model;


public enum OutboxType {

    ACCOUNTING("accountingServiceKafkaProducer"),
    SECURITY("securityServiceKafkaProducer"),
    PROFILER("notificationServiceKafkaProducer");

    private String type;

    OutboxType(String type) {

    }
}
