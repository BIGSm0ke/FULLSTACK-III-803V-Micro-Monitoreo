package com.microservicio.monitoreo.service;

import com.microservicio.monitoreo.dto.StatsResponse;
import com.microservicio.monitoreo.model.Monitoreo;
import com.microservicio.monitoreo.repository.MonitoreoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jdbc.core.JdbcTemplate;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MonitoreoServiceTest {

    @Mock
    private MonitoreoRepository repository;

    @Mock
    private JdbcTemplate jdbcTemplate;

    @InjectMocks
    private MonitoreoService monitoreoService;

    private Monitoreo fireActivo;
    private Monitoreo fireControlado;

    @BeforeEach
    void setUp() {
        fireActivo = new Monitoreo();
        fireActivo.setId(1L);
        fireActivo.setLat(-33.4489);
        fireActivo.setLng(-70.6693);
        fireActivo.setSeverity("alta");
        fireActivo.setFireType("forestal");
        fireActivo.setStatus("en_sitio");
        fireActivo.setReporteId(10L);

        fireControlado = new Monitoreo();
        fireControlado.setId(2L);
        fireControlado.setSeverity("baja");
        fireControlado.setStatus("controlado");
    }

    @Test
    void getActiveFires_DebeRetornarSoloActivos() {
        when(repository.findByStatusNot("controlado")).thenReturn(List.of(fireActivo));

        List<Monitoreo> resultado = monitoreoService.getActiveFires();

        assertFalse(resultado.isEmpty());
        assertEquals(1, resultado.size());
        assertEquals("en_sitio", resultado.get(0).getStatus());
        verify(repository, times(1)).findByStatusNot("controlado");
    }

    @Test
    void getActiveFires_SinActivos_DebeRetornarListaVacia() {
        when(repository.findByStatusNot("controlado")).thenReturn(List.of());

        List<Monitoreo> resultado = monitoreoService.getActiveFires();

        assertTrue(resultado.isEmpty());
    }

    @Test
    void findById_CuandoExiste_DebeRetornarFire() {
        when(repository.findById(1L)).thenReturn(Optional.of(fireActivo));

        Optional<Monitoreo> resultado = monitoreoService.findById(1L);

        assertTrue(resultado.isPresent());
        assertEquals("alta", resultado.get().getSeverity());
    }

    @Test
    void findById_CuandoNoExiste_DebeRetornarVacio() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        Optional<Monitoreo> resultado = monitoreoService.findById(99L);

        assertFalse(resultado.isPresent());
    }

    @Test
    void getStats_DebeCalcularEstadisticas() {
        when(repository.count()).thenReturn(5L);
        when(repository.countByStatusNot("controlado")).thenReturn(3L);
        when(repository.countActiveBySeverity()).thenReturn(List.of(
                new Object[]{"alta", 2L},
                new Object[]{"media", 1L}
        ));
        when(repository.countActiveByType()).thenReturn(List.of(
                new Object[]{"forestal", 2L},
                new Object[]{"urbano", 1L}
        ));

        StatsResponse stats = monitoreoService.getStats();

        assertEquals(5L, stats.getTotal());
        assertEquals(3L, stats.getActive());
        assertEquals(2L, stats.getBySeverity().get("alta"));
        assertEquals(1L, stats.getBySeverity().get("media"));
        assertEquals(2L, stats.getByType().get("forestal"));
        assertEquals(1L, stats.getByType().get("urbano"));
    }

    @Test
    void getStats_SinDatos_DebeRetornarCeros() {
        when(repository.count()).thenReturn(0L);
        when(repository.countByStatusNot("controlado")).thenReturn(0L);
        when(repository.countActiveBySeverity()).thenReturn(List.of());
        when(repository.countActiveByType()).thenReturn(List.of());

        StatsResponse stats = monitoreoService.getStats();

        assertEquals(0L, stats.getTotal());
        assertEquals(0L, stats.getActive());
        assertTrue(stats.getBySeverity().isEmpty());
        assertTrue(stats.getByType().isEmpty());
    }

    @Test
    void deleteById_CuandoTieneReporte_DebeEliminarAlertasYFire() {
        when(repository.findById(1L)).thenReturn(Optional.of(fireActivo));

        monitoreoService.deleteById(1L);

        verify(jdbcTemplate, times(1)).update("DELETE FROM alertas WHERE reporte_id = ?", 10L);
        verify(repository, times(1)).deleteById(1L);
    }

    @Test
    void deleteById_CuandoNoTieneReporte_NoDebeEliminarAlertas() {
        fireActivo.setReporteId(null);
        when(repository.findById(1L)).thenReturn(Optional.of(fireActivo));

        monitoreoService.deleteById(1L);

        verify(jdbcTemplate, never()).update(anyString(), any(Object[].class));
        verify(repository, times(1)).deleteById(1L);
    }

    @Test
    void deleteById_CuandoNoExiste_NoDebeHacerNada() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        monitoreoService.deleteById(99L);

        verify(jdbcTemplate, never()).update(anyString(), any(Object[].class));
        verify(repository, times(1)).deleteById(99L);
    }

    @Test
    void save_DebeGuardarYRetornar() {
        when(repository.save(any(Monitoreo.class))).thenReturn(fireActivo);

        Monitoreo resultado = monitoreoService.save(fireActivo);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        verify(repository, times(1)).save(fireActivo);
    }
}
