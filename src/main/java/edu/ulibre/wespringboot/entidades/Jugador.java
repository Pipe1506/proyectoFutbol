package edu.ulibre.wespringboot.entidades;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "Jugador")
@Table(name = "JUGADORES")
@Builder
public class Jugador implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_JUGADORES")
    @SequenceGenerator(name = "SEQ_JUGADORES", sequenceName = "SEQ_JUGADORES", allocationSize = 1)
    @Column(name = "JUG_CODIGO", nullable = false)
    private long serial;

    @Column(name = "EQU_NOMBRE", nullable = false)
    private String nombre;

    @Column(name = "EQU_EDAD", nullable = false)
    private String edad;

    @Column(name = "EQU_POSICION", nullable = false)
    private String posicion;

    @Column(name = "EQU_GOLES", nullable = false)
    private String goles;

}