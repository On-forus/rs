package ru.service.service.resignationservice.outbox.scheduler;

import ru.service.service.resignationservice.outbox.service.impl.OutboxServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Slf4j
@RequiredArgsConstructor
@Component
public class OutboxScheduler {
    private final OutboxServiceImpl outboxService;

    @Scheduled(fixedDelay = 5_000)
    public void run(){
        log.info("OutboxScheduler Started");
        outboxService.processAll();
        log.info("OutboxScheduler Finished");
    }
}
