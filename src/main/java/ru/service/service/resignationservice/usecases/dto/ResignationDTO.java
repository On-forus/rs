package ru.service.service.resignationservice.usecases.dto;

import ru.service.service.resignationservice.usecases.service.template.enums.Status;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.util.UUID;

public record ResignationDTO(

        Long id,

        @NotNull
        String name,

        @NotNull
        String surname,

        @NotNull
        UUID cvUuid,

        @NotNull
        @PositiveOrZero
        BigDecimal budget,

        @NotNull
        @Enumerated(EnumType.STRING)
        Status status

) {

}
