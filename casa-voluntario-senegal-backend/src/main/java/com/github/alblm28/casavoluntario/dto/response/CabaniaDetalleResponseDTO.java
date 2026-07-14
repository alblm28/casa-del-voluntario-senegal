package com.github.alblm28.casavoluntario.dto.response;

import com.github.alblm28.casavoluntario.entity.enums.TipoCama;

import java.math.BigDecimal;
import java.util.List;

public record CabaniaDetalleResponseDTO(
        Long id,
        String nombre,
        String descripcion,
        Integer capacidad,
        TipoCama tipoCama,
        Boolean enchufe,
        Boolean mosquitera,
        Boolean cocina,
        BigDecimal precioNoche,
        List<String> imagenesUrl
) {}