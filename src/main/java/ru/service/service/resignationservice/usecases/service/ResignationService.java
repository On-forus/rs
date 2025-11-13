package ru.service.service.resignationservice.usecases.service;

import ru.service.service.resignationservice.persistense.entity.Resignation;
import ru.service.service.resignationservice.usecases.dto.ResignationDTO;
import ru.service.service.resignationservice.usecases.dto.ResignationRequestDTO;
import ru.service.service.resignationservice.usecases.dto.ResignationResponseDTO;
import ru.service.service.resignationservice.usecases.service.template.enums.Status;

public interface ResignationService {
    ResignationResponseDTO createResignationRequest(ResignationRequestDTO request);

    ResignationDTO findById(Long id);

    ResignationDTO updateResignation(ResignationDTO resignation, Long id);

    Resignation saveResignation(Resignation resignation, Status status);

}
