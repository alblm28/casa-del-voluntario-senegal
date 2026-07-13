package com.github.alblm28.casavoluntario.repository;

import com.github.alblm28.casavoluntario.entity.Imagen;
import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
import java.util.Optional;

//@Repository
public interface ImagenRepository extends JpaRepository<Imagen, Long> {

    Optional<Imagen> findByUrl(String url);
}