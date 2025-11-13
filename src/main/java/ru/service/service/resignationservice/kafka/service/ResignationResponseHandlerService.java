package ru.service.service.resignationservice.kafka.service;

import ru.service.jdmik4.core.accounting.BudgetAllocationEvent;
import ru.service.jdmik4.core.profiler.CvUpdatedEvent;
import ru.service.jdmik4.core.security.SecurityCheckEvent;

public interface ResignationResponseHandlerService {
    void budgetAllocationEventHandler(BudgetAllocationEvent event);

    void securityCheckEventHandler(SecurityCheckEvent event);

    void profilerServiceHandler(CvUpdatedEvent event);
}
