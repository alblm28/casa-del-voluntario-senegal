package com.github.alblm28.casavoluntario.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

import com.github.alblm28.casavoluntario.entity.enums.EstadoSolicitud;

import jakarta.persistence.EnumType;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;

@Table(name = "solicitud")
@Entity
@Getter
@Setter
@NoArgsConstructor
public class Solicitud {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Column(nullable = false, length = 50)
    private String nombre;

    @NotBlank(message = "El primer apellido es obligatorio")
    @Column(nullable = false, length = 50)
    private String apellido1;

    @Column(length = 50)
    private String apellido2;

    @Email(message = "Formato de email no válido")
    @NotBlank(message = "El email es obligatorio")
    @Column(nullable = false)
    private String email;

    @NotBlank(message = "La nacionalidad es obligatoria")
    @Column(nullable = false, length = 100)
    private String nacionalidad;

    @NotBlank(message = "El documento de identidad es obligatorio")
    @Column(nullable = false, length = 20)
    private String documentoIdentidad;

    // TODO patron regex para el telefono con prefijo
    @NotNull(message = "El teléfono es obligatorio")
    @Column(nullable = false)
    private String telefono;

    @NotNull(message = "La fecha de inicio es obligatoria")
    @Column(nullable = false)
    private LocalDate fechaInicio;

    @NotNull(message = "La fecha de fin es obligatoria")
    @Column(nullable = false)
    private LocalDate fechaFin;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String mensaje;

    @OneToMany(mappedBy = "solicitud", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SolicitudCabania> cabanias = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    private EstadoSolicitud estado = EstadoSolicitud.PENDIENTE;
}
