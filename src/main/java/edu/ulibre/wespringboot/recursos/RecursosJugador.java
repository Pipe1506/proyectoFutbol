package edu.ulibre.wespringboot.recursos;

import edu.ulibre.wespringboot.dto.JugadorDto;
import edu.ulibre.wespringboot.servicios.ServicioJugadores;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RecursosJugador {
    @Autowired
    ServicioJugadores servicioJugadores;


    @GetMapping({  "/jugadores"})
    public String listarJugadores(Model model){

        model.addAttribute("jugadores",servicioJugadores.obtenerJugadores());
        return "jugadores";
    }
    @GetMapping("/jugadores/nuevo")
    public String mostrarFormulario(Model model){
        JugadorDto jugadorDto = new JugadorDto();
        model.addAttribute("eljugador", jugadorDto);
        return "jugador";
    }
    @PostMapping("/jugadores")
    public String registrarEquipo(@ModelAttribute("eljugador") JugadorDto jugador) {
        servicioJugadores.registrar(jugador);
        return "redirect:/jugadores";
    }
}