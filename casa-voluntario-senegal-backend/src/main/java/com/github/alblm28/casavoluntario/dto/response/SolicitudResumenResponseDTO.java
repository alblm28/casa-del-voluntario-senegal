//lista solicitudes
package com.github.alblm28.casavoluntario.dto.response;
import java.time.LocalDate;

import com.github.alblm28.casavoluntario.entity.enums.EstadoSolicitud;

public record SolicitudResumenResponseDTO(
        Long id,
        String nombreCompleto, //unir en service
        LocalDate fechaInicio,
        LocalDate fechaFin,
        String cabanias,
        EstadoSolicitud estado
) {}