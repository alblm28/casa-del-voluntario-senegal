package com.github.alblm28.casavoluntario.controller;

import com.github.alblm28.casavoluntario.dto.request.SolicitudRequestDTO;
import com.github.alblm28.casavoluntario.dto.request.SolicitudRequestDTO.SolicitudEstadoRequestDTO;
import com.github.alblm28.casavoluntario.dto.response.SolicitudDetalleResponseDTO;
import com.github.alblm28.casavoluntario.dto.response.SolicitudResumenResponseDTO;
import com.github.alblm28.casavoluntario.service.SolicitudService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
//import com.github.alblm28.casavoluntario.entity.enums.EstadoSolicitud;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class SolicitudController {

    private final SolicitudService solicitudService;

    @PostMapping("/solicitudes")
    public ResponseEntity<Map<String, String>> crear(
            @Valid @RequestBody SolicitudRequestDTO dto) {
        solicitudService.crear(dto);

        return ResponseEntity
                .status(201)
                .body(Map.of("mensaje", "Solicitud enviada correctamente"));
    }

    @GetMapping("/admin/solicitudes")
    public ResponseEntity<List<SolicitudResumenResponseDTO>> listar() {
        return ResponseEntity.ok(solicitudService.listarResumenes());
    }

    @GetMapping("/admin/solicitudes/{id}")
    public ResponseEntity<SolicitudDetalleResponseDTO> detalle(
            @PathVariable Long id) {
        return ResponseEntity.ok(solicitudService.obtenerDetalle(id));
    }

    @DeleteMapping("/admin/solicitudes/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        solicitudService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/admin/solicitudes/{id}")
    public ResponseEntity<SolicitudDetalleResponseDTO> editar(
            @PathVariable Long id,
            @Valid @RequestBody SolicitudRequestDTO dto) {
        return ResponseEntity.ok(solicitudService.editar(id, dto));
    }

    @PatchMapping("/admin/solicitudes/{id}/estado")
    public ResponseEntity<SolicitudDetalleResponseDTO> cambiarEstado(
            @PathVariable Long id,
            @Valid @RequestBody SolicitudEstadoRequestDTO dto) {
        return ResponseEntity.ok(solicitudService.cambiarEstado(id, dto.estado()));
    }
}