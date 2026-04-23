package edu.ulibre.wespringboot.repositorios;

import edu.ulibre.wespringboot.dto.JugadorDto;
import edu.ulibre.wespringboot.entidades.Jugador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface RepositorioJugador extends JpaRepository<Jugador, Long>, JpaSpecificationExecutor<Jugador> {
}
