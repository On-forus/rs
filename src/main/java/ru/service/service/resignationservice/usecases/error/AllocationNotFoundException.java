package ru.service.service.resignationservice.usecases.error;

public class AllocationNotFoundException extends Exception {
    public AllocationNotFoundException(String message) {
        super(message);
    }
}
