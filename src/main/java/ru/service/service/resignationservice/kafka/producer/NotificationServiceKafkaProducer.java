package ru.service.service.resignationservice.kafka.producer;


import ru.service.jdmik4.core.notifications.NotificationCommand;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class NotificationServiceKafkaProducer implements KafkaProducerBean {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Value(value = "${kafka.topic.notification-send-requests.name}")
    private String notificationEventTopic;

    public void notificationSendCommand(NotificationCommand event, String cvUuid) {
        kafkaTemplate.send(notificationEventTopic, cvUuid, event).whenComplete(
                (result, throwable) -> {
                    if (throwable != null) {
                        log.error("Error send notification-send-requests topic: {}", throwable.getMessage(), throwable);
                    } else {
                        log.info("Result send notification-send-requests topic: {}", result.getRecordMetadata().toString());
                    }
                }
        );
    }
}
