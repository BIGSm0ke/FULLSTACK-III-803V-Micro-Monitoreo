package com.microservicio.monitoreo.controller;

import com.microservicio.monitoreo.dto.MonitoreoResponse;
import com.microservicio.monitoreo.dto.StatsResponse;
import com.microservicio.monitoreo.service.MonitoreoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/monitoreo")
public class MonitoreoController {

    private final MonitoreoService monitoreoService;

    public MonitoreoController(MonitoreoService monitoreoService) {
        this.monitoreoService = monitoreoService;
    }

    @GetMapping("/active")
    public ResponseEntity<List<MonitoreoResponse>> getActiveFires() {
        List<MonitoreoResponse> fires = monitoreoService.getActiveFires()
                .stream()
                .map(MonitoreoResponse::fromEntity)
                .collect(Collectors.toList());
        return ResponseEntity.ok(fires);
    }

    @GetMapping("/fires/{id}")
    public ResponseEntity<MonitoreoResponse> getFireById(@PathVariable Long id) {
        return monitoreoService.findById(id)
                .map(fire -> ResponseEntity.ok(MonitoreoResponse.fromEntity(fire)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/stats")
    public ResponseEntity<StatsResponse> getStats() {
        return ResponseEntity.ok(monitoreoService.getStats());
    }

    @DeleteMapping("/fires/{id}")
    public ResponseEntity<Void> deleteFire(@PathVariable Long id) {
        if (monitoreoService.findById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        monitoreoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
