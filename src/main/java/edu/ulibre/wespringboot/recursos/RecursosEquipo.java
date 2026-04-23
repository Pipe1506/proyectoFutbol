package edu.ulibre.wespringboot.recursos;

import edu.ulibre.wespringboot.dto.EquipoDto;
import edu.ulibre.wespringboot.servicios.ServicioEquipos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RecursosEquipo {
    @Autowired
    ServicioEquipos servicioEquipos;


    @GetMapping({  "/equipos"})
    public String listarEquipos(Model model){

        model.addAttribute("equipos",servicioEquipos.obtenerEquipos());
        return "equipos";
    }
    @GetMapping("/equipos/nuevo")
    public String mostrarFormulario(Model model){
        EquipoDto equipoDto = new EquipoDto();
        model.addAttribute("elequipo", equipoDto);
        return "crear_equipo";
    }
    @PostMapping("/equipos")
    public String registrarEquipo(@ModelAttribute("elequipo") EquipoDto equipo) {
        servicioEquipos.registrar(equipo);
        return "redirect:/equipos";
    }
}
