//pag principal
package com.github.alblm28.casavoluntario.dto.response;
import java.util.List;

public record CabaniaResumenResponseDTO(
        Long id,
        String nombre,
        Integer capacidad,
        List<String> imagenesUrl
) {}