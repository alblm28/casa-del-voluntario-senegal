package com.github.alblm28.casavoluntario.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "cabania_imagen", 
     uniqueConstraints = @UniqueConstraint(name = "uk_cabania_imagen_orden",
        columnNames = {"cabania_id", "orden"}
    ))
@Entity
@Getter
@Setter
@NoArgsConstructor
public class CabaniaImagen {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer orden;

    @ManyToOne(optional = false)
    @JoinColumn(name = "cabania_id")
    private Cabania cabania;

    @ManyToOne(optional = false)
    @JoinColumn(name = "imagen_id")
    private Imagen imagen;
}
