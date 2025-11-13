package ru.service.service.resignationservice.kafka.producer;

import ru.service.jdmik4.core.security.SecurityCheckCommand;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class SecurityServiceKafkaProducer implements KafkaProducerBean{

    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Value(value = "${kafka.topic.security-check-requests.name}")
    private String securityCheckTopic;

    public void securityCheckSendCommand(SecurityCheckCommand command, String cvUuid) {
        kafkaTemplate.send(securityCheckTopic, cvUuid, command).whenComplete(
                (result, throwable) -> {
                    if (throwable != null) {
                        log.error("Error security-check-requests topic: {}", throwable.getMessage(), throwable);
                    } else {
                        log.info("Result security-check-requests topic: {}", result.getRecordMetadata().toString());
                    }
                }
        );
    }
}
