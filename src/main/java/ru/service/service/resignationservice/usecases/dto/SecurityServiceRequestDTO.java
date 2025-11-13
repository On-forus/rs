package ru.service.service.resignationservice.usecases.dto;


import ru.service.jdmik4.core.RequestType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record SecurityServiceRequestDTO(
        @NotNull
        @Schema(description = "External request ID")
        Long requestId,

        @NotNull
        @Schema(description = "request Type")
        RequestType type,

        @NotNull
        @Schema(description = "Employee name")
        String name,

        @NotNull
        @Schema(description = "Employee surname")
        String surname,

        @NotNull
        @Schema(description = "Employee cvUuid")
        UUID cvUuid
) {

}
