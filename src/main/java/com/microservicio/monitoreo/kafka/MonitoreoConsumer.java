package com.microservicio.monitoreo.kafka;

import com.microservicio.monitoreo.model.Monitoreo;
import com.microservicio.monitoreo.service.MonitoreoService;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

@Service
@ConditionalOnProperty(name = "kafka.enabled", havingValue = "true")
public class MonitoreoConsumer {

    private final MonitoreoService monitoreoService;

    public MonitoreoConsumer(MonitoreoService monitoreoService) {
        this.monitoreoService = monitoreoService;
    }

    @KafkaListener(topics = "nuevo-reporte-incendio", groupId = "monitoreo-group")
    public void consumeReporte(Map<String, Object> payload) {
        Monitoreo monitoreo = new Monitoreo();
        monitoreo.setLat(toDouble(payload.get("lat")));
        monitoreo.setLng(toDouble(payload.get("lng")));
        monitoreo.setSeverity((String) payload.getOrDefault("severity", "media"));
        monitoreo.setFireType((String) payload.getOrDefault("fireType", "forestal"));
        monitoreo.setVisible((String) payload.getOrDefault("visible", "humo"));
        monitoreo.setAddress((String) payload.getOrDefault("address", "Sin dirección"));
        monitoreo.setName((String) payload.getOrDefault("name", "Anónimo"));
        monitoreo.setPhone((String) payload.get("phone"));
        monitoreo.setTimestamp(LocalDateTime.now());
        monitoreo.setStatus("recibido");
        monitoreo.setStatusHistory("[{\"status\":\"recibido\",\"time\":\"" +
                LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm")) + "\"}]");
        monitoreoService.save(monitoreo);
    }

    private Double toDouble(Object value) {
        if (value instanceof Number) return ((Number) value).doubleValue();
        if (value instanceof String) return Double.parseDouble((String) value);
        return null;
    }
}
