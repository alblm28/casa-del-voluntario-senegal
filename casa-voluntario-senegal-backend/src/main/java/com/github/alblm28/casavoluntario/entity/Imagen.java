package com.github.alblm28.casavoluntario.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.validation.constraints.NotBlank;

@Table(name = "imagen")
@Entity
@Getter
@Setter
@NoArgsConstructor
public class Imagen {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // TODO regex url
    @NotBlank(message = "Debe indicar una URL")
    @Column(nullable = false, unique = true, length = 500)
    private String url;

    @Column(length = 50)
    private String nombre;
}
