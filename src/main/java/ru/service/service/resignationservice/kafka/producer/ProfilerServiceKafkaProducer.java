package ru.service.service.resignationservice.kafka.producer;

import ru.service.jdmik4.core.profiler.CvUpdateCommand;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class ProfilerServiceKafkaProducer implements KafkaProducerBean {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Value(value = "${kafka.topic.profiler-update-requests.name}")
    private String profilerTopicName;

    public void cvUpdateSendCommand(CvUpdateCommand command, String cvUuid) {

        kafkaTemplate.send(profilerTopicName, cvUuid, command).whenComplete(
                (result, throwable) -> {
                    if (throwable != null) {
                        log.error("Error topic.profiler-update-requests topic: {}", throwable.getMessage(), throwable);
                    } else {
                        log.info("Result topic.profiler-update-requests topic: {}", result.getRecordMetadata().toString());
                    }
                }
        );

    }
}
