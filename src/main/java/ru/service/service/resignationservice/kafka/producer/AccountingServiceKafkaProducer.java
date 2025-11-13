package ru.service.service.resignationservice.kafka.producer;

import ru.service.jdmik4.core.accounting.BudgetAllocationCommand;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class AccountingServiceKafkaProducer implements KafkaProducerBean{

    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Value(value = "${kafka.topic.accounting-allocate-requests.name}")
    private String accountingAllocateTopic;

    public void allocatedBudgetSendCommand(BudgetAllocationCommand command, String cvUuid) {

        kafkaTemplate.send(accountingAllocateTopic, cvUuid, command).whenComplete(
                (result, throwable)->{
                    if(throwable!=null){
                        log.error("Error send accounting-allocate-request topic: {}", throwable.getMessage(),throwable);
                    } else{
                        log.info("Result send accounting-allocate-request topic: {}", result.getRecordMetadata().toString());
                    }
                }
        );

    }

}
