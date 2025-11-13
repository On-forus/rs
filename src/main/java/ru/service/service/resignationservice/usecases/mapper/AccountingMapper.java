package ru.service.service.resignationservice.usecases.mapper;

import ru.service.jdmik4.core.accounting.BudgetAllocationCommand;
import ru.service.service.resignationservice.usecases.dto.AccountingServiceRequestDTO;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AccountingMapper {

    BudgetAllocationCommand toCommand(AccountingServiceRequestDTO request);

}
