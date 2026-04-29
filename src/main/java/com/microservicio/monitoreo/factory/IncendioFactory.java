package com.microservicio.monitoreo.factory;

import com.microservicio.monitoreo.dto.IncendioDTO;
import com.microservicio.monitoreo.model.Incendio;
import org.springframework.stereotype.Component;

@Component
public class IncendioFactory {
    public Incendio dtoToEntity(IncendioDTO dto) {
        return Incendio.builder()
                .latitud(dto.getLatitud())
                .longitud(dto.getLongitud())
                .estado(dto.getEstado())
                .build();
    }
}