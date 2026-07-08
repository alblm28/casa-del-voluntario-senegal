package com.github.alblm28.casavoluntario.entity;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
 
import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode
public class SolicitudCabaniaId implements Serializable {
 
    private Solicitud solicitud;
 
    private Cabania cabania;
}
