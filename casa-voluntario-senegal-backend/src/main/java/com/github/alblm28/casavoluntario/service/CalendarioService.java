package com.github.alblm28.casavoluntario.service;

import com.github.alblm28.casavoluntario.dto.response.CalendarioResponseDTO;
import com.github.alblm28.casavoluntario.entity.BloqueoCabania;
import com.github.alblm28.casavoluntario.entity.SolicitudCabania;
import com.github.alblm28.casavoluntario.repository.BloqueoCabaniaRepository;
import com.github.alblm28.casavoluntario.repository.SolicitudCabaniaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CalendarioService {

        private final BloqueoCabaniaRepository bloqueoCabaniaRepository;
        private final SolicitudCabaniaRepository solicitudCabaniaRepository;

        @Transactional(readOnly = true)
        public List<CalendarioResponseDTO> obtenerEventos(
                        LocalDate fechaInicio,
                        LocalDate fechaFin) {

                List<CalendarioResponseDTO> eventos = new ArrayList<>();

                // fin definido
                List<BloqueoCabania> bloqueosConFin = bloqueoCabaniaRepository.findConFechaFinEnRango(fechaInicio,
                                fechaFin);

                for (BloqueoCabania b : bloqueosConFin) {
                        eventos.add(toEventoBloqueo(b));
                }

                // fin indefinido
                List<BloqueoCabania> bloqueosIndefinidos = bloqueoCabaniaRepository
                                .findIndefinidosActivosAntes(fechaFin);

                for (BloqueoCabania b : bloqueosIndefinidos) {
                        eventos.add(toEventoBloqueo(b));
                }

                List<SolicitudCabania> solicitudesCabania = solicitudCabaniaRepository.findSolapadasEnRango(fechaInicio,
                                fechaFin);

                for (SolicitudCabania sc : solicitudesCabania) {
                        String descripcion = sc.getSolicitud().getNombre()
                                        + " " + sc.getSolicitud().getApellido1();

                        eventos.add(new CalendarioResponseDTO(
                                        sc.getCabania().getNombre(),
                                        sc.getCabania().getId(),
                                        sc.getSolicitud().getFechaInicio(),
                                        sc.getSolicitud().getFechaFin(),
                                        "SOLICITUD",
                                        descripcion));
                }

                return eventos;
        }

        // a calendario

        private CalendarioResponseDTO toEventoBloqueo(BloqueoCabania b) {
                return new CalendarioResponseDTO(
                                b.getCabania().getNombre(),
                                b.getCabania().getId(),
                                b.getFechaInicio(),
                                b.getFechaFin(), // puede ser null
                                "BLOQUEO",
                                b.getMotivo().name());
        }
}