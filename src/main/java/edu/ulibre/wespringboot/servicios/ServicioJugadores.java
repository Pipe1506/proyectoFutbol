package edu.ulibre.wespringboot.servicios;

import edu.ulibre.wespringboot.dto.JugadorDto;
import edu.ulibre.wespringboot.entidades.Jugador;
import edu.ulibre.wespringboot.exception.ResourceNotFoundException;
import edu.ulibre.wespringboot.repositorios.RepositorioJugador;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;

@AllArgsConstructor
@Service
public class ServicioJugadores implements Serializable {

    @Autowired
    private final RepositorioJugador repoJugador;

    private final ModelMapper modelMapper = new ModelMapper();

    public JugadorDto registrar(JugadorDto jugadorDto) {

        Jugador elJugador = Jugador.builder()
                .nombre(jugadorDto.getNombre())
                .edad(jugadorDto.getEdad())
                .posicion(jugadorDto.getPosicion())
                .goles(jugadorDto.getGoles())
                .build();
        repoJugador.save(elJugador);

        return modelMapper.map(elJugador, JugadorDto.class);
    }
    public List<JugadorDto> obtenerJugadores() {
        TypeToken<List<JugadorDto>> typeToken = new TypeToken<>() {};
        return modelMapper.map(repoJugador.findAll(), typeToken.getType());

    }
    public JugadorDto obtenerJugador(long serial) {
        Jugador jugador = repoJugador.findById(serial).orElseThrow(
                ResourceNotFoundException::new);

        return modelMapper.map(jugador, JugadorDto.class);

    }
    public JugadorDto actualizar(JugadorDto jugadorDto) {
        repoJugador.save(modelMapper.map(jugadorDto, Jugador.class));
        return jugadorDto;

    }
    public void eliminar(long serial) {

        repoJugador.deleteById(serial);


    }
}