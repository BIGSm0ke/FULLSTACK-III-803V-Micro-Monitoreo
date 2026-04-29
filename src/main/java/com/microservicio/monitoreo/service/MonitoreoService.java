package com.microservicio.monitoreo.service;

import com.microservicio.monitoreo.model.Incendio;
import com.microservicio.monitoreo.repository.IncendioRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MonitoreoService {

    @Autowired
    private IncendioRepository repository;

    public List<Incendio> listarTodo() {
        return repository.findAll();
    }

    @CircuitBreaker(name = "ms-externo", fallbackMethod = "metodoFallback")
    public String verificarEstadoRemoto() {
        return "Conexión exitosa con servicio externo";
    }

    public String metodoFallback(Throwable e) {
        return "Servicio externo no disponible temporalmente. Modo de contingencia activo.";
    }
}