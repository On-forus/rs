package ru.service.service.resignationservice.usecases.dto;

import ru.service.service.resignationservice.usecases.service.template.enums.Status;

import java.math.BigDecimal;
import java.util.UUID;

public record ResignationResponseDTO (

       Long id,

       UUID cvUuid,

       BigDecimal budget,

       Status status

){
}
