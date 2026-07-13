package com.github.alblm28.casavoluntario.repository;

import com.github.alblm28.casavoluntario.entity.CabaniaImagen;
import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
import java.util.List;

//@Repository
public interface CabaniaImagenRepository extends JpaRepository<CabaniaImagen, Long> {

    List<CabaniaImagen> findByCabaniaIdOrderByOrdenAsc(Long cabaniaId);
}