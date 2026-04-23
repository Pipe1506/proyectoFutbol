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
public class JugadorDto implements Serializable{
    private long serial;
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;
    @NotBlank(message = "La edad es obligatoria")
    private String edad;
    @NotBlank(message = "La posicion es obligatoria")
    private String posicion;
    @NotBlank(message = "Los goles son obligatorios")
    private String goles;
}
