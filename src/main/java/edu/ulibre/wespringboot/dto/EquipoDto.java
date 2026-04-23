package edu.ulibre.wespringboot.dto;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;
@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
public class EquipoDto implements Serializable{
    private long serial;
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;
    @NotBlank(message = "La liga es obligatoria")
    private String liga;
    @NotBlank(message = "Los goles son obligatorios")
    private String goles;
    @NotBlank(message = "La descripción es obligatoria")
    private String descripcion;
}