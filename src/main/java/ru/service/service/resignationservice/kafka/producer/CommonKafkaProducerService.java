package ru.service.service.resignationservice.kafka.producer;

import ru.service.jdmik4.core.accounting.BudgetAllocationCommand;
import ru.service.jdmik4.core.notifications.NotificationCommand;
import ru.service.jdmik4.core.profiler.CvUpdateCommand;
import ru.service.jdmik4.core.security.SecurityCheckCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CommonKafkaProducerService {

    private final AccountingServiceKafkaProducer accountingServiceKafkaProducer;
    private final SecurityServiceKafkaProducer securityServiceKafkaProducer;
    private final NotificationServiceKafkaProducer notificationServiceKafkaProducer;
    private final ProfilerServiceKafkaProducer profilerServiceKafkaProducer;

    public void allocateBudget(BudgetAllocationCommand command, String cvUuid) {
        accountingServiceKafkaProducer.allocatedBudgetSendCommand(command, cvUuid);
    }

    public void securityCheckStatus(SecurityCheckCommand command, String cvUuid) {
        securityServiceKafkaProducer.securityCheckSendCommand(command, cvUuid);
    }

    public void notificationEvent(NotificationCommand event, String cvUuid){
        notificationServiceKafkaProducer.notificationSendCommand(event, cvUuid);
    }

    public void profilerCvUpdateCommand(CvUpdateCommand command, String cvUuid) {
        profilerServiceKafkaProducer.cvUpdateSendCommand(command, cvUuid);
    }

}