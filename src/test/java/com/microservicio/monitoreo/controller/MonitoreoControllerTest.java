package com.microservicio.monitoreo.controller;

import com.microservicio.monitoreo.dto.StatsResponse;
import com.microservicio.monitoreo.model.Monitoreo;
import com.microservicio.monitoreo.service.MonitoreoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(MonitoreoController.class)
class MonitoreoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private MonitoreoService monitoreoService;

    @Test
    void getActiveFires_DebeRetornar200() throws Exception {
        Monitoreo fire = new Monitoreo();
        fire.setId(1L);
        fire.setSeverity("alta");
        fire.setFireType("forestal");
        fire.setStatus("en_sitio");

        when(monitoreoService.getActiveFires()).thenReturn(List.of(fire));

        mockMvc.perform(get("/api/monitoreo/active"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].severity").value("alta"));
    }

    @Test
    void getActiveFires_SinActivos_DebeRetornar200ListaVacia() throws Exception {
        when(monitoreoService.getActiveFires()).thenReturn(List.of());

        mockMvc.perform(get("/api/monitoreo/active"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isEmpty());
    }

    @Test
    void getFireById_CuandoExiste_DebeRetornar200() throws Exception {
        Monitoreo fire = new Monitoreo();
        fire.setId(5L);
        fire.setSeverity("critica");
        fire.setFireType("urbano");

        when(monitoreoService.findById(5L)).thenReturn(Optional.of(fire));

        mockMvc.perform(get("/api/monitoreo/fires/5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(5))
                .andExpect(jsonPath("$.severity").value("critica"));
    }

    @Test
    void getFireById_CuandoNoExiste_DebeRetornar404() throws Exception {
        when(monitoreoService.findById(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/monitoreo/fires/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void getStats_DebeRetornar200ConDatos() throws Exception {
        StatsResponse stats = new StatsResponse(10L, 4L,
                Map.of("alta", 2L, "media", 2L),
                Map.of("forestal", 3L, "urbano", 1L));

        when(monitoreoService.getStats()).thenReturn(stats);

        mockMvc.perform(get("/api/monitoreo/stats"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.total").value(10))
                .andExpect(jsonPath("$.active").value(4))
                .andExpect(jsonPath("$.bySeverity.alta").value(2))
                .andExpect(jsonPath("$.byType.forestal").value(3));
    }

    @Test
    void deleteFire_CuandoExiste_DebeRetornar204() throws Exception {
        Monitoreo fire = new Monitoreo();
        fire.setId(1L);

        when(monitoreoService.findById(1L)).thenReturn(Optional.of(fire));

        mockMvc.perform(delete("/api/monitoreo/fires/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void deleteFire_CuandoNoExiste_DebeRetornar404() throws Exception {
        when(monitoreoService.findById(99L)).thenReturn(Optional.empty());

        mockMvc.perform(delete("/api/monitoreo/fires/99"))
                .andExpect(status().isNotFound());
    }
}
