package com.microservicio.monitoreo.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "incendios_monitoreo")
@Data
public class Incendio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String ubicacion;
    private Double latitud;
    private Double longitud;
    private String estado; 
    private LocalDateTime fechaReporte;
}