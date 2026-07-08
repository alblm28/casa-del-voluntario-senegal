package com.github.alblm28.casavoluntario.dto.response;
import java.time.LocalDate;

public record CalendarioEventoResponseDTO(
    
        String cabanaNombre,
        Long cabaniaId,
        LocalDate fechaInicio,
        LocalDate fechaFin,
        String tipo,//color en front
        String descripcion
) {}