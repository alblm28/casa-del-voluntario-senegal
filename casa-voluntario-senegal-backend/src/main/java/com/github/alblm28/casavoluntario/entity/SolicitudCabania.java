package com.github.alblm28.casavoluntario.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Table(name = "solicitud_cabania")
@Entity
@Getter
@Setter
@NoArgsConstructor
@IdClass(SolicitudCabaniaId.class)
public class SolicitudCabania {
    @Id
    @ManyToOne(optional = false)
    @JoinColumn(name = "solicitud_id", nullable = false)
    private Solicitud solicitud;

    @Id 
    @ManyToOne(optional = false)
    @JoinColumn(name = "cabania_id", nullable = false)
    private Cabania cabania; 
}
