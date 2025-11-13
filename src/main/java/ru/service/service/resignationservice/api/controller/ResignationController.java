package ru.service.service.resignationservice.api.controller;

import ru.service.service.resignationservice.usecases.dto.ErrorResponse;
import ru.service.service.resignationservice.usecases.dto.ResignationDTO;
import ru.service.service.resignationservice.usecases.dto.ResignationRequestDTO;
import ru.service.service.resignationservice.usecases.dto.ResignationResponseDTO;
import ru.service.service.resignationservice.usecases.service.ResignationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("api/v1/resignation")
@RequiredArgsConstructor
@Tag(name = "Resignation Controller ", description = "Api for ResignationService")
@Slf4j
public class ResignationController {

    private final ResignationService resignationService;

    @Operation(summary = "Create resignation request", description = "Необходимо ввести данные для создания запроса")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Create",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResignationResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Validation error",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Response server error",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))

    })
    @PostMapping("/request")
    public ResponseEntity<ResignationResponseDTO> createResignation(@RequestBody ResignationRequestDTO request) {
        log.info("Start resignation request {}", request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(resignationService.createResignationRequest(request));
    }


    @Operation(summary = "Get request by id", description = "Необходимо ввести ID для получения записи")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successful",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResignationDTO.class))),
            @ApiResponse(responseCode = "400", description = "Validation error",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Response server error",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @GetMapping("request/{requestId}")
    public ResponseEntity<ResignationDTO> getResignationById(@PathVariable Long requestId) {
        log.info("Get request by requestId {}", requestId);
        return ResponseEntity.status(HttpStatus.OK)
                .body(resignationService.findById(requestId));
    }


    @Operation(summary = "Update resignation request by id", description = "Необходимо ввести ID и данные для обновления записи")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Request created",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResignationDTO.class))),
            @ApiResponse(responseCode = "400", description = "Validation error",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Response server error",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PutMapping("request/{requestId}")
    public ResponseEntity<ResignationDTO> updateResignationById(@PathVariable Long requestId, @RequestBody ResignationDTO resignation) {
        log.info("Update resignation request, which has requestId: {}", requestId);

        return ResponseEntity.status(HttpStatus.OK)
                .body(resignationService.updateResignation(resignation, requestId));
    }


}
