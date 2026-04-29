package com.microservicio.monitoreo.controller;

import com.microservicio.monitoreo.model.Incendio;
import com.microservicio.monitoreo.service.MonitoreoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/monitoreo")
@CrossOrigin(origins = "*") 
public class MonitoreoController {

    @Autowired
    private MonitoreoService service;

    @GetMapping("/focos")
    public List<Incendio> obtenerFocos() {
        return service.listarTodo();
    }
}
