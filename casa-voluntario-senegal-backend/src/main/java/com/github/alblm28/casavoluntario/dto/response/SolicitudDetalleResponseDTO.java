package com.github.alblm28.casavoluntario.dto.response;

import java.time.LocalDate;
import java.util.List;

import com.github.alblm28.casavoluntario.entity.enums.EstadoSolicitud;

public record SolicitudDetalleResponseDTO(
        Long id,
        String nombre,
        String apellido1,
        String apellido2,
        String nacionalidad,
        String documentoIdentidad,
        String email,
        String telefono,
        LocalDate fechaInicio,
        LocalDate fechaFin,
        String mensaje,
        List<String> cabanias,
        EstadoSolicitud estado
) {}