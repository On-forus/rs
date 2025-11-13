package ru.service.service.resignationservice.persistense.repository;

import ru.service.service.resignationservice.persistense.entity.Resignation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResignationRepository extends JpaRepository<Resignation, Long> {
}
