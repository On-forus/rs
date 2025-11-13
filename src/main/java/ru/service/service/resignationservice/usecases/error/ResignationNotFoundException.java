package ru.service.service.resignationservice.usecases.error;

public class ResignationNotFoundException extends RuntimeException {

    public ResignationNotFoundException(String message) {
        super(message);
    }
}
