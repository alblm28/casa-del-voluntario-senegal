package com.github.alblm28.casavoluntario.repository;

import com.github.alblm28.casavoluntario.entity.SolicitudCabania;
import com.github.alblm28.casavoluntario.entity.SolicitudCabaniaId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
//import org.springframework.stereotype.Repository;
import java.util.List;

//@Repository
public interface SolicitudCabaniaRepository extends JpaRepository<SolicitudCabania, SolicitudCabaniaId> {

    List<SolicitudCabania> findBySolicitudId(Long solicitudId);
    List<SolicitudCabania> findByCabaniaId(Long cabaniaId);
    
    @Query("SELECT sc FROM SolicitudCabania sc " +
           "WHERE sc.solicitud.fechaInicio <= :fechaFin " +
           "AND sc.solicitud.fechaFin >= :fechaInicio")
    List<SolicitudCabania> findSolapadasEnRango(
            @Param("fechaInicio") LocalDate fechaInicio,
            @Param("fechaFin") LocalDate fechaFin
    );
}