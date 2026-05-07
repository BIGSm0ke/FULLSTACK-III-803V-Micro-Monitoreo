package com.microservicio.monitoreo.service;

import com.microservicio.monitoreo.dto.StatsResponse;
import com.microservicio.monitoreo.model.Monitoreo;
import com.microservicio.monitoreo.repository.MonitoreoRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class MonitoreoService {

    private final MonitoreoRepository repository;
    private final JdbcTemplate jdbcTemplate;

    public MonitoreoService(MonitoreoRepository repository, JdbcTemplate jdbcTemplate) {
        this.repository = repository;
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Monitoreo> getActiveFires() {
        return repository.findByStatusNot("controlado");
    }

    public Optional<Monitoreo> findById(Long id) {
        return repository.findById(id);
    }

    public StatsResponse getStats() {
        long total = repository.count();
        long active = repository.countByStatusNot("controlado");

        List<Object[]> bySeverityRaw = repository.countActiveBySeverity();
        Map<String, Long> bySeverity = new HashMap<>();
        for (Object[] row : bySeverityRaw) {
            bySeverity.put((String) row[0], (Long) row[1]);
        }

        List<Object[]> byTypeRaw = repository.countActiveByType();
        Map<String, Long> byType = new HashMap<>();
        for (Object[] row : byTypeRaw) {
            byType.put((String) row[0], (Long) row[1]);
        }

        return new StatsResponse(total, active, bySeverity, byType);
    }

    public void deleteById(Long id) {
        Monitoreo fire = repository.findById(id).orElse(null);
        if (fire != null && fire.getReporteId() != null) {
            jdbcTemplate.update("DELETE FROM alertas WHERE reporte_id = ?", fire.getReporteId());
        }
        repository.deleteById(id);
    }

    public Monitoreo save(Monitoreo monitoreo) {
        return repository.save(monitoreo);
    }
}
