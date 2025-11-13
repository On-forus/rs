package ru.service.service.resignationservice.usecases.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.util.UUID;


public record ResignationRequestDTO(

        @NotNull
        @Schema(description = "Employee name")
        String name,

        @NotNull
        @Schema(description = "Employee surname")
        String surname,

        @NotNull
        @Schema(description = "Employee cvUuid")
        UUID cvUuid,

        @NotNull
        @PositiveOrZero
        @Schema(description = "request budget")
        BigDecimal budget

) {

}
