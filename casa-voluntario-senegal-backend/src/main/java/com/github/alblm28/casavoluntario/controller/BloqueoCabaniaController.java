package com.github.alblm28.casavoluntario.controller;

import com.github.alblm28.casavoluntario.dto.request.BloqueoCabaniaRequestDTO;
import com.github.alblm28.casavoluntario.entity.BloqueoCabania;
import com.github.alblm28.casavoluntario.service.BloqueoCabaniaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController

@RequestMapping("/api/admin/cabanias")
@RequiredArgsConstructor
public class BloqueoCabaniaController {

    private final BloqueoCabaniaService bloqueoCabaniaService;

    @GetMapping("/{cabaniaId}/bloqueos")
    public ResponseEntity<List<BloqueoCabania>> listar(
            @PathVariable Long cabaniaId) {
        return ResponseEntity.ok(
                bloqueoCabaniaService.listarPorCabania(cabaniaId));
    }

    @PostMapping("/{cabaniaId}/bloqueos")
    public ResponseEntity<Void> crear(
            @PathVariable Long cabaniaId,
            @Valid @RequestBody BloqueoCabaniaRequestDTO dto) {
        bloqueoCabaniaService.crear(cabaniaId, dto);
        return ResponseEntity.status(201).build();
    }

    @DeleteMapping("/{cabaniaId}/bloqueos/{bloqueoId}")
    public ResponseEntity<Void> eliminar(
            @PathVariable Long cabaniaId,
            @PathVariable Long bloqueoId) {
        bloqueoCabaniaService.eliminar(bloqueoId);
        return ResponseEntity.noContent().build();
    }
}