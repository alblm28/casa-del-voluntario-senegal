package com.github.alblm28.casavoluntario.entity;

import java.time.LocalDate;

import com.github.alblm28.casavoluntario.entity.enums.MotivoBloqueo;

import jakarta.persistence.Column;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.EnumType;
import jakarta.validation.constraints.NotNull;

@Table(name = "bloqueo_cabania")
@Entity
@Getter
@Setter
@NoArgsConstructor
public class BloqueoCabania {
   
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "La fecha de inicio es obligatoria")
    @Column(nullable = false)
    private LocalDate fechaInicio;

    // puede ser null xq contempla mantenimientos indefinidos
    private LocalDate fechaFin;

    @NotNull(message = "El motivo es obligatorio")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MotivoBloqueo motivo;

    @ManyToOne(optional = false)
    @JoinColumn(name = "cabania_id", nullable = false)
    private Cabania cabania;


}
