package ru.service.service.resignationservice.persistense.entity;

import ru.service.service.resignationservice.usecases.service.template.enums.Status;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcType;
import org.hibernate.type.descriptor.jdbc.VarcharJdbcType;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "resignations")
public class Resignation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @NotNull
    @Column(name = "name")
    private String name;
    @NotNull
    @Column(name = "surname")
    private String surname;
    @NotNull
    @Column(name = "cvuuid")
    @JdbcType(VarcharJdbcType.class)
    private UUID cvUuid;
    @NotNull
    @PositiveOrZero
    @Column(name = "budget")
    private BigDecimal budget;
    @NotNull
    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private Status status;
}
