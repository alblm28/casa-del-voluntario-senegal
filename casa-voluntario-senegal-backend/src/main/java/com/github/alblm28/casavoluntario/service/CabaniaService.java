package com.github.alblm28.casavoluntario.service;

import com.github.alblm28.casavoluntario.dto.request.CabaniaRequestDTO;
import com.github.alblm28.casavoluntario.dto.response.CabaniaDetalleResponseDTO;
import com.github.alblm28.casavoluntario.dto.response.CabaniaResumenResponseDTO;
import com.github.alblm28.casavoluntario.entity.Cabania;
import com.github.alblm28.casavoluntario.entity.CabaniaImagen;
import com.github.alblm28.casavoluntario.entity.Imagen;
import com.github.alblm28.casavoluntario.repository.CabaniaImagenRepository;
import com.github.alblm28.casavoluntario.repository.CabaniaRepository;
import com.github.alblm28.casavoluntario.repository.ImagenRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
//import java.util.ArrayList;
import java.util.List;


@Service
@RequiredArgsConstructor
public class CabaniaService {

    private final CabaniaRepository cabaniaRepository;
    private final ImagenRepository imagenRepository;
    private final CabaniaImagenRepository cabaniaImagenRepository;

    //publico general
    @Transactional(readOnly = true)
    public List<CabaniaResumenResponseDTO> listarResumenes() {
        return cabaniaRepository.findAll()
                .stream()
                .map(this::toResumenDTO)
                .toList();
    }
//publico detalle
    @Transactional(readOnly = true)
    public CabaniaDetalleResponseDTO obtenerDetalle(Long id) {
        Cabania cabania = cabaniaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cabaña no encontrada con id: " + id));
        return toDetalleDTO(cabania);
    }
//admin crear
    @Transactional
    public CabaniaDetalleResponseDTO crear(CabaniaRequestDTO dto) {
        Cabania cabania = new Cabania();
        rellenarCampos(cabania, dto);
        cabaniaRepository.save(cabania);
        guardarImagenes(cabania, dto.getImagenesUrl());
        return toDetalleDTO(cabania);
    }

   // admin editar
    @Transactional
    public CabaniaDetalleResponseDTO editar(Long id, CabaniaRequestDTO dto) {
        Cabania cabania = cabaniaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cabaña no encontrada con id: " + id));

        rellenarCampos(cabania, dto);

        cabania.getImagenes().clear();
        guardarImagenes(cabania, dto.getImagenesUrl());

        cabaniaRepository.save(cabania);
        return toDetalleDTO(cabania);
    }
//admin eliminar
    @Transactional
    public void eliminar(Long id) {
        if (!cabaniaRepository.existsById(id)) {
            throw new EntityNotFoundException("Cabaña con id: " + id + "no encontrada");
        }
        cabaniaRepository.deleteById(id);
    }

   
    private void rellenarCampos(Cabania cabania, CabaniaRequestDTO dto) {
        cabania.setNombre(dto.getNombre());
        cabania.setDescripcion(dto.getDescripcion());
        cabania.setCapacidad(dto.getCapacidad());
        cabania.setTipoCama(dto.getTipoCama());
        cabania.setEnchufe(dto.getEnchufe());
        cabania.setMosquitera(dto.getMosquitera());
        cabania.setCocina(dto.getCocina());
        cabania.setPrecioNoche(dto.getPrecioNoche());
        
    }


    private void guardarImagenes(Cabania cabania, List<String> urls) {
        if (urls == null || urls.isEmpty()) return;

        for (int i = 0; i < urls.size(); i++) {
            String url = urls.get(i);

          
            Imagen imagen = imagenRepository.findByUrl(url)
                    .orElseGet(() -> {
                        Imagen nueva = new Imagen();
                        nueva.setUrl(url);
                        return imagenRepository.save(nueva);
                    });

            CabaniaImagen cabaniaImagen = new CabaniaImagen();
            cabaniaImagen.setCabania(cabania);
            cabaniaImagen.setImagen(imagen);
            cabaniaImagen.setOrden(i + 1);
            cabaniaImagenRepository.save(cabaniaImagen);

            cabania.getImagenes().add(cabaniaImagen);
        }
    }
//a DTO
    private CabaniaResumenResponseDTO toResumenDTO(Cabania cabania) {
        List<String> listaDeUrls = cabaniaImagenRepository
                .findByCabaniaIdOrderByOrdenAsc(cabania.getId())
                .stream()
                .map(ci -> ci.getImagen().getUrl())
                .toList();

        return new CabaniaResumenResponseDTO(
                cabania.getId(),
                cabania.getNombre(),
                cabania.getCapacidad(),
                cabania.getPrecioNoche(),
                listaDeUrls
        );
    }
    private CabaniaDetalleResponseDTO toDetalleDTO(Cabania cabania) {
        List<String> urls = cabaniaImagenRepository
                .findByCabaniaIdOrderByOrdenAsc(cabania.getId())
                .stream()
                .map(ci -> ci.getImagen().getUrl())
                .toList();

        return new CabaniaDetalleResponseDTO(
                cabania.getId(),
                cabania.getNombre(),
                cabania.getDescripcion(),
                cabania.getCapacidad(),
                cabania.getTipoCama(),
                cabania.getEnchufe(),
                cabania.getMosquitera(),
                cabania.getCocina(),
                cabania.getPrecioNoche(),
                urls
        );
    }
}