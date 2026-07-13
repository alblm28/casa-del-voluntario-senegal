package com.github.alblm28.casavoluntario.entity;

import com.github.alblm28.casavoluntario.entity.enums.TipoCama;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.GenerationType;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import java.math.BigDecimal;
import jakarta.validation.constraints.DecimalMin;
import java.util.ArrayList;
import java.util.List;

@Table(name = "cabania")
@Entity
@Getter
@Setter
@NoArgsConstructor
public class Cabania {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.0", inclusive = true, message = "El precio no puede ser negativo")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precioNoche;

    @NotBlank(message = "La descripción es obligatoria")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String descripcion;

    @NotNull(message = "La capacidad es obligatoria")
    @Column(nullable = false)
    private Integer capacidad;

    @NotNull(message = "El tipo de cama es obligatorio")
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TipoCama tipoCama;

    @NotNull(message = "Debe indicar si tiene enchufes")
    @Column(nullable = false)
    private Boolean enchufe;

    @NotNull(message = "Debe indicar si tiene mosquiteras")
    @Column(nullable = false)
    private Boolean mosquitera;

     @NotNull(message = "Debe indicar si tiene cocina propia")
    @Column(nullable = false)
    private Boolean cocina;

    //relaciones

    @OneToMany(mappedBy = "cabania", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CabaniaImagen> imagenes = new ArrayList<>();

    @OneToMany(mappedBy = "cabania")
    private List<SolicitudCabania> solicitudes = new ArrayList<>();

    @OneToMany(mappedBy = "cabania", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BloqueoCabania> bloqueos= new ArrayList<>();

    
}
