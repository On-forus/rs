package ru.service.service.resignationservice.usecases.dto;


import ru.service.jdmik4.core.RequestType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record AccountingServiceRequestDTO(

        @NotNull
        @Schema(description = "External request ID")
        Long requestId,

        @NotNull
        @Schema(description = "Request Type")
        RequestType type,

        @NotNull
        @Schema(description = "Budget request")
        @PositiveOrZero
        BigDecimal budget

) {

}
