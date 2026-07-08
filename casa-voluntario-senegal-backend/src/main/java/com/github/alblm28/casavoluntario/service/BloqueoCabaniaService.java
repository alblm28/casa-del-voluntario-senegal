package com.github.alblm28.casavoluntario.service;

import com.github.alblm28.casavoluntario.dto.request.BloqueoCabaniaRequestDTO;
import com.github.alblm28.casavoluntario.entity.BloqueoCabania;
import com.github.alblm28.casavoluntario.entity.Cabania;
import com.github.alblm28.casavoluntario.repository.BloqueoCabaniaRepository;
import com.github.alblm28.casavoluntario.repository.CabaniaRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BloqueoCabaniaService {

    private final BloqueoCabaniaRepository bloqueoCabaniaRepository;
    private final CabaniaRepository cabaniaRepository;

    //admin bloquea cabania desde su detalle
    @Transactional
    public void crear(Long cabaniaId, BloqueoCabaniaRequestDTO dto) {

        //comprobar fechas
        if (dto.getFechaFin() != null &&
            !dto.getFechaFin().isAfter(dto.getFechaInicio())) {
            throw new IllegalArgumentException("La fecha de fin debe ser posterior a la de inicio");
        }

        Cabania cabania = cabaniaRepository.findById(cabaniaId)
                .orElseThrow(() -> new EntityNotFoundException("Cabaña con id: " + cabaniaId + "no encontrada"));

        BloqueoCabania bloqueo = new BloqueoCabania();
        bloqueo.setCabania(cabania);
        bloqueo.setFechaInicio(dto.getFechaInicio());
        bloqueo.setFechaFin(dto.getFechaFin());
        bloqueo.setMotivo(dto.getMotivo());
        bloqueoCabaniaRepository.save(bloqueo);
    }

   //eliminar bloqueo
    @Transactional
    public void eliminar(Long bloqueoId) {
        if (!bloqueoCabaniaRepository.existsById(bloqueoId)) {
            throw new EntityNotFoundException("Bloqueo con id: " + bloqueoId+ "no encontrado");
        }
        bloqueoCabaniaRepository.deleteById(bloqueoId);
    }

    //ver bloqueos
    @Transactional(readOnly = true)
    public List<BloqueoCabania> listarPorCabania(Long cabaniaId) {
        return bloqueoCabaniaRepository.findByCabaniaId(cabaniaId);
    }
}