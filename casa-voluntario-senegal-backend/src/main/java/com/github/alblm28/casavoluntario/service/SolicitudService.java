package com.github.alblm28.casavoluntario.service;

import com.github.alblm28.casavoluntario.dto.request.SolicitudRequestDTO;
import com.github.alblm28.casavoluntario.dto.response.SolicitudDetalleResponseDTO;
import com.github.alblm28.casavoluntario.dto.response.SolicitudResumenResponseDTO;
import com.github.alblm28.casavoluntario.entity.Cabania;
import com.github.alblm28.casavoluntario.entity.Solicitud;
import com.github.alblm28.casavoluntario.entity.SolicitudCabania;
import com.github.alblm28.casavoluntario.entity.enums.EstadoSolicitud;
import com.github.alblm28.casavoluntario.repository.CabaniaRepository;
import com.github.alblm28.casavoluntario.repository.SolicitudCabaniaRepository;
import com.github.alblm28.casavoluntario.repository.SolicitudRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SolicitudService {

    private final SolicitudRepository solicitudRepository;
    private final CabaniaRepository cabaniaRepository;
    private final SolicitudCabaniaRepository solicitudCabaniaRepository;

    // publico: crear nueva solicitud
    @Transactional
    public void crear(SolicitudRequestDTO dto) {

        if (!dto.getFechaFin().isAfter(dto.getFechaInicio())) {
            throw new IllegalArgumentException("La fecha de fin debe ser posterior a la de inicio");
        }

        List<Cabania> cabanias = cabaniaRepository.findAllById(dto.getCabaniaIds());
        if (cabanias.size() != dto.getCabaniaIds().size()) {
            throw new EntityNotFoundException("Una o más cabañas no existen");
        }

        Solicitud solicitud = new Solicitud();
        solicitud.setNombre(dto.getNombre());
        solicitud.setApellido1(dto.getApellido1());
        solicitud.setApellido2(dto.getApellido2());
        solicitud.setDocumentoIdentidad(dto.getDocumentoIdentidad());
        solicitud.setNacionalidad(dto.getNacionalidad());
        solicitud.setEmail(dto.getEmail());
        solicitud.setTelefono(dto.getTelefono());
        solicitud.setFechaInicio(dto.getFechaInicio());
        solicitud.setFechaFin(dto.getFechaFin());
        solicitud.setMensaje(dto.getMensaje());

        for (Cabania cabania : cabanias) {
            SolicitudCabania sc = new SolicitudCabania();
            sc.setSolicitud(solicitud);
            sc.setCabania(cabania);
            solicitud.getCabanias().add(sc);
        }

        solicitudRepository.save(solicitud);
    }

    // lista admin
    @Transactional(readOnly = true)
    public List<SolicitudResumenResponseDTO> listarResumenes() {
        return solicitudRepository.findAll()
                .stream()
                .map(this::toResumenDTO)
                .toList();
    }

    // detalle admin
    @Transactional(readOnly = true)
    public SolicitudDetalleResponseDTO obtenerDetalle(Long id) {
        Solicitud solicitud = solicitudRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Solicitud no encontrada con id: " + id));
        return toDetalleDTO(solicitud);
    }

    // admin edita datos y relacion con cabanias
    @Transactional
    public SolicitudDetalleResponseDTO editar(Long id, SolicitudRequestDTO dto) {
        if (!dto.getFechaFin().isAfter(dto.getFechaInicio())) {
            throw new IllegalArgumentException("La fecha de fin debe ser posterior a la de inicio");
        }

        Solicitud solicitud = solicitudRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Solicitud no encontrada con id: " + id));

        solicitud.setNombre(dto.getNombre());
        solicitud.setApellido1(dto.getApellido1());
        solicitud.setApellido2(dto.getApellido2());
        solicitud.setDocumentoIdentidad(dto.getDocumentoIdentidad());
        solicitud.setNacionalidad(dto.getNacionalidad());
        solicitud.setEmail(dto.getEmail());
        solicitud.setTelefono(dto.getTelefono());
        solicitud.setFechaInicio(dto.getFechaInicio());
        solicitud.setFechaFin(dto.getFechaFin());
        solicitud.setMensaje(dto.getMensaje());

        List<Cabania> nuevasCabanias = cabaniaRepository.findAllById(dto.getCabaniaIds());
        if (nuevasCabanias.size() != dto.getCabaniaIds().size()) {
            throw new EntityNotFoundException("Una o más cabañas no existen");
        }

        solicitud.getCabanias().clear();

        for (Cabania cabania : nuevasCabanias) {
            SolicitudCabania sc = new SolicitudCabania();
            sc.setSolicitud(solicitud);
            sc.setCabania(cabania);
            solicitud.getCabanias().add(sc);
        }

        Solicitud guardada = solicitudRepository.save(solicitud);
        return toDetalleDTO(guardada);
    }

    // admin cambia el estado
    @Transactional
    public SolicitudDetalleResponseDTO cambiarEstado(Long id, EstadoSolicitud nuevoEstado) {
        Solicitud solicitud = solicitudRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Solicitud no encontrada con id: " + id));

        solicitud.setEstado(nuevoEstado);
        Solicitud guardada = solicitudRepository.save(solicitud);

        return toDetalleDTO(guardada);
    }

    // admin elimina
    @Transactional
    public void eliminar(Long id) {
        if (!solicitudRepository.existsById(id)) {
            throw new EntityNotFoundException("Solicitud no encontrada con id: " + id);
        }
        solicitudRepository.deleteById(id);
    }

    private SolicitudResumenResponseDTO toResumenDTO(Solicitud solicitud) {
        List<String> nombresCabanas = solicitudCabaniaRepository
                .findBySolicitudId(solicitud.getId())
                .stream()
                .map(sc -> sc.getCabania().getNombre())
                .toList();

        String textoCabanas;
        if (nombresCabanas.size() <= 2) {
            textoCabanas = String.join(", ", nombresCabanas);
        } else {
            textoCabanas = nombresCabanas.size() + " cabañas";
        }

        String nombreCompleto = solicitud.getNombre() + " " + solicitud.getApellido1();

        return new SolicitudResumenResponseDTO(
                solicitud.getId(),
                nombreCompleto,
                solicitud.getFechaInicio(),
                solicitud.getFechaFin(),
                textoCabanas,
                solicitud.getEstado());
    }

    private SolicitudDetalleResponseDTO toDetalleDTO(Solicitud solicitud) {
        List<String> nombresCabanas = solicitudCabaniaRepository
                .findBySolicitudId(solicitud.getId())
                .stream()
                .map(sc -> sc.getCabania().getNombre())
                .toList();

        return new SolicitudDetalleResponseDTO(
                solicitud.getId(),
                solicitud.getNombre(),
                solicitud.getApellido1(),
                solicitud.getApellido2(),
                solicitud.getNacionalidad(),
                solicitud.getDocumentoIdentidad(),
                solicitud.getEmail(),
                solicitud.getTelefono(),
                solicitud.getFechaInicio(),
                solicitud.getFechaFin(),
                solicitud.getMensaje(),
                nombresCabanas,
                solicitud.getEstado());
    }
}