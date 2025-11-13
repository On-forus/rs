package ru.service.service.resignationservice.outbox.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity(name = "outbox")
@Table(name = "resignation_outbox")
@Getter
@Setter
public class OutboxRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "payload")
    private String payload;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "type")
    private OutboxType type;

    @Column(name = "cvuuid")
    private String cvuuid;
}
