package ru.service.service.resignationservice.usecases.mapper;

import ru.service.service.resignationservice.persistense.entity.Resignation;
import ru.service.service.resignationservice.usecases.dto.ResignationDTO;
import ru.service.service.resignationservice.usecases.dto.ResignationRequestDTO;
import ru.service.service.resignationservice.usecases.dto.ResignationResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ResignationMapper {
    ResignationDTO toDTO(Resignation resignation);
    Resignation toEntity(ResignationDTO resignationDTO);
    ResignationResponseDTO entityToResponse(Resignation resignation);
    Resignation requestToEntity(ResignationRequestDTO request);

    @Mapping(target = "id", ignore = true)
    Resignation updateEntity( ResignationDTO requestDto, @MappingTarget Resignation resignation);

}
