//crear o editar cabaña
package com.github.alblm28.casavoluntario.dto.request;

import com.github.alblm28.casavoluntario.entity.enums.TipoCama;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;

import java.math.BigDecimal;
import java.util.List;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CabaniaRequestDTO {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 50, message = "El nombre no puede superar 50 caracteres")
    private String nombre;

    @NotBlank(message = "La descripción es obligatoria")
    private String descripcion;

    @NotNull(message = "La capacidad es obligatoria")

    @Min(value = 1, message = "La capacidad mínima es 1")
    private Integer capacidad;

    @NotNull(message = "El tipo de cama es obligatorio")
    private TipoCama tipoCama;

    @NotNull(message = "Indica si hay enchufe")
    private Boolean enchufe;

    @NotNull(message = "Indica si hay mosquitera")
    private Boolean mosquitera;

    @NotNull(message = "Indica si tiene cocina propia")
    private Boolean cocina;

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.0", inclusive = true, message = "El precio no puede ser negativo")
    private BigDecimal precioNoche;

    private List<String> imagenesUrl;
}