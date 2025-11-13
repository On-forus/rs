package ru.service.service.resignationservice.usecases.service.template.enums;

public enum RequestType {
    RESIGNATION("resignation"),
    SECURITY("security"),
    ALLOCATION("allocation");

    String name;

    RequestType(String name){this.name = name;}
}
