package ru.service.service.resignationservice.usecases.error;

public class AllocationRequestException extends RuntimeException {
    public AllocationRequestException(String message) {
        super(message);
    }

}
