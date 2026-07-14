//pag principal
package com.github.alblm28.casavoluntario.dto.response;
import java.math.BigDecimal;
import java.util.List;

public record CabaniaResumenResponseDTO(
        Long id,
        String nombre,
        Integer capacidad,
        BigDecimal precioNoche,
        List<String> imagenesUrl
        
) {}