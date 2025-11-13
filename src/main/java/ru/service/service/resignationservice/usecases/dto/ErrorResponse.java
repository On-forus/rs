package ru.service.service.resignationservice.usecases.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

import java.time.ZonedDateTime;

public record ErrorResponse (

        @NotNull
        @Schema(description = "Error status code")
        int statusCode,

        @NotNull
        @Schema(description = "Error message")
        String message,

        @NotNull
        @Schema(description = "Error timestamp with TZ")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", timezone = "UTC")
        ZonedDateTime timeStamp

){
}
