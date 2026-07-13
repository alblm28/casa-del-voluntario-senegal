package com.github.alblm28.casavoluntario.repository;

import com.github.alblm28.casavoluntario.entity.Solicitud;
import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

//@Repository
public interface SolicitudRepository extends JpaRepository<Solicitud, Long> {

    List<Solicitud> findByEmail(String email);
    List<Solicitud> findByFechaInicioLessThanEqualAndFechaFinGreaterThanEqual(
            LocalDate fechaFin,
            LocalDate fechaInicio
    );
}