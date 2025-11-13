package ru.service.service.resignationservice.outbox.repository;


import ru.service.service.resignationservice.outbox.model.OutboxRecord;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OutboxRepository extends JpaRepository<OutboxRecord, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT o FROM outbox o WHERE o.createdAt <= CURRENT_TIMESTAMP ORDER BY o.createdAt ASC")
    List<OutboxRecord> selectForProcessing();
}
