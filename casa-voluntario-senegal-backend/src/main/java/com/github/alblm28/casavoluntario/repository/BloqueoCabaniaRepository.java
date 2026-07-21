package com.github.alblm28.casavoluntario.repository;

import com.github.alblm28.casavoluntario.entity.BloqueoCabania;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;


public interface BloqueoCabaniaRepository extends JpaRepository<BloqueoCabania, Long> {
        List<BloqueoCabania> findByCabaniaId(Long cabaniaId);

        List<BloqueoCabania> findByCabaniaIdAndFechaInicioLessThanEqualAndFechaFinGreaterThanEqual(
                        Long cabaniaId,
                        LocalDate fechaFin,
                        LocalDate fechaInicio);

        List<BloqueoCabania> findByCabaniaIdAndFechaFinIsNullAndFechaInicioLessThanEqual(
                        Long cabaniaId,
                        LocalDate fechaFin);

        // para el calendario
        @Query("SELECT b FROM BloqueoCabania b " +
                        "WHERE b.fechaFin IS NOT NULL " +
                        "AND b.fechaInicio <= :fechaFin " +
                        "AND b.fechaFin >= :fechaInicio")
        List<BloqueoCabania> findConFechaFinEnRango(
                        @Param("fechaInicio") LocalDate fechaInicio,
                        @Param("fechaFin") LocalDate fechaFin);

        @Query("SELECT b FROM BloqueoCabania b " +
                        "WHERE b.fechaFin IS NULL " +
                        "AND b.fechaInicio <= :fechaFin")
        List<BloqueoCabania> findIndefinidosActivosAntes(
                        @Param("fechaFin") LocalDate fechaFin);
}