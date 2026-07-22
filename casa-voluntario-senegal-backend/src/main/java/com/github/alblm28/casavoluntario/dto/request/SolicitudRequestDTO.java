//formulario usuario
package com.github.alblm28.casavoluntario.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.util.List;

import com.github.alblm28.casavoluntario.entity.enums.EstadoSolicitud;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class SolicitudRequestDTO {

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 50, message = "El nombre no puede superar 50 caracteres")
        private String nombre;

        @NotBlank(message = "El primer apellido es obligatorio")
        @Size(max = 50, message = "El apellido no puede superar 50 caracteres")
        private String apellido1;

        @Size(max = 50, message = "El apellido no puede superar 50 caracteres")
        private String apellido2;

        @NotBlank(message = "La nacionalidad es obligatoria")
        @Size(max = 20, message = "La nacionalidad no puede superar 20 caracteres")
        private String nacionalidad;

        @NotBlank(message = "El documento de identidad es obligatorio")
        @Size(max = 20, message = "El documento de identidad no puede superar 20 caracteres")
        private String documentoIdentidad;

        @NotBlank(message = "El email es obligatorio")
        @Email(message = "Formato de email no válido")
        private String email;

        @NotBlank(message = "El teléfono es obligatorio")
        @Pattern(regexp = "^\\+?[1-9]\\d{0,3}[\\s\\-]?(?:\\(?\\d{1,4}\\)?[\\s\\-]?){1,5}\\d{1,9}$", message = "Formato de teléfono no válido. Ejemplo: +34 612 345 678")
        private String telefono;

        @NotNull(message = "La fecha de inicio es obligatoria")
        private LocalDate fechaInicio;

        @NotNull(message = "La fecha de fin es obligatoria")
        private LocalDate fechaFin;

        @NotBlank(message = "El mensaje es obligatorio")
        private String mensaje;

        @NotEmpty(message = "Debes seleccionar al menos una cabaña")
        private List<Long> cabaniaIds;

        public record SolicitudEstadoRequestDTO(
                        @NotNull(message = "El estado es obligatorio") EstadoSolicitud estado) {
        }
}