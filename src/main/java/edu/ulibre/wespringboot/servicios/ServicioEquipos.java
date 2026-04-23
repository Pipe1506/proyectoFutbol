package edu.ulibre.wespringboot.servicios;


import edu.ulibre.wespringboot.dto.EquipoDto;
import edu.ulibre.wespringboot.entidades.Equipo;
import edu.ulibre.wespringboot.exception.ResourceNotFoundException;
import edu.ulibre.wespringboot.repositorios.RespositorioEquipo;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;

@AllArgsConstructor
@Service
public class ServicioEquipos implements Serializable {

    @Autowired
    private final RespositorioEquipo repoEquipo;

    private final ModelMapper modelMapper = new ModelMapper();

    public EquipoDto registrar(EquipoDto equipoDto) {

        Equipo elEquipo = Equipo.builder()
                .nombre(equipoDto.getNombre())
                .liga(equipoDto.getLiga())
                .goles(equipoDto.getGoles())
                .descripcion(equipoDto.getDescripcion())
                .build();
                repoEquipo.save(elEquipo);

        return modelMapper.map(elEquipo, EquipoDto.class);
    }
    public List<EquipoDto> obtenerEquipos() {
        TypeToken<List<EquipoDto>> typeToken = new TypeToken<>() {};
        return modelMapper.map(repoEquipo.findAll(), typeToken.getType());

    }
    public EquipoDto obtenerEquipo(long serial) {
        Equipo equipo = repoEquipo.findById(serial).orElseThrow(
            ResourceNotFoundException::new);

        return modelMapper.map(equipo, EquipoDto.class);

    }
    public EquipoDto actualizar(EquipoDto equipoDto) {
        repoEquipo.save(modelMapper.map(equipoDto, Equipo.class));
        return equipoDto;

    }
    public void eliminar(long serial) {

        repoEquipo.deleteById(serial);


    }
}
