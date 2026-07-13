package com.github.alblm28.casavoluntario.controller;

import com.github.alblm28.casavoluntario.dto.request.CabaniaRequestDTO;
import com.github.alblm28.casavoluntario.dto.response.CabaniaDetalleResponseDTO;
import com.github.alblm28.casavoluntario.dto.response.CabaniaResumenResponseDTO;
import com.github.alblm28.casavoluntario.service.CabaniaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class CabaniaController {

    private final CabaniaService cabaniaService;

    @GetMapping("/cabanias")
    public ResponseEntity<List<CabaniaResumenResponseDTO>> listar() {
        return ResponseEntity.ok(cabaniaService.listarResumenes());
    }

    @GetMapping("/cabanias/{id}")
    public ResponseEntity<CabaniaDetalleResponseDTO> detalle(
            @PathVariable Long id) {
        return ResponseEntity.ok(cabaniaService.obtenerDetalle(id));
    }

    @PostMapping("/admin/cabanias")
    public ResponseEntity<CabaniaDetalleResponseDTO> crear(
            @Valid @RequestBody CabaniaRequestDTO dto) {
        return ResponseEntity.status(201).body(cabaniaService.crear(dto));
    }

    @PutMapping("/admin/cabanias/{id}")
    public ResponseEntity<CabaniaDetalleResponseDTO> editar(
            @PathVariable Long id,
            @Valid @RequestBody CabaniaRequestDTO dto) {
        return ResponseEntity.ok(cabaniaService.editar(id, dto));
    }

    @DeleteMapping("/admin/cabanias/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        cabaniaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}