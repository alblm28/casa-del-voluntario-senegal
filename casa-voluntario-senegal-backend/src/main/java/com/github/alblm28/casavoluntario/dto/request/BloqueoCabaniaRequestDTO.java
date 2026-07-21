//gestionar fechas admin

package com.github.alblm28.casavoluntario.dto.request;

import com.github.alblm28.casavoluntario.entity.enums.MotivoBloqueo;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor  
public class BloqueoCabaniaRequestDTO {

    @NotNull(message = "La fecha de inicio es obligatoria")
    private LocalDate fechaInicio;
    private LocalDate fechaFin;

    @NotNull(message = "El motivo es obligatorio")
    private MotivoBloqueo motivo;
}