package ru.service.service.resignationservice.usecases.mapper;

import ru.service.jdmik4.core.security.SecurityCheckCommand;
import ru.service.service.resignationservice.usecases.dto.SecurityServiceRequestDTO;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SecurityMapper {
    SecurityCheckCommand toCommand(SecurityServiceRequestDTO request);
}
