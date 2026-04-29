package com.microservicio.monitoreo.service;

import com.microservicio.monitoreo.dto.IncendioDTO;
import com.microservicio.monitoreo.repository.IncendioRepository;
import com.microservicio.monitoreo.factory.IncendioFactory;
import com.microservicio.monitoreo.model.Incendio;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MonitoreoService {

    private final IncendioRepository repository;
    private final IncendioFactory factory;

    @CircuitBreaker(name = "monitoreoCB", fallbackMethod = "fallbackMonitoreo")
    public String registrarIncendio(IncendioDTO dto) {
        repository.save(factory.dtoToEntity(dto));
        return "Foco de incendio registrado en el mapa interactivo.";
    }

    public String fallbackMonitoreo(IncendioDTO dto, Throwable t) {
        return "El sistema de mapas no está disponible actualmente. El reporte se sincronizará pronto.";
    }

    public List<Incendio> listarTodo() {
        throw new UnsupportedOperationException("Unimplemented method 'listarTodo'");
    }
}