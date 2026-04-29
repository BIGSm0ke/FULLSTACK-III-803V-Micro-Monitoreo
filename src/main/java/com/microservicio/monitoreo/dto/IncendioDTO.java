package com.microservicio.monitoreo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IncendioDTO {
    private Long id;
    private Double latitud;
    private Double longitud;
    private String estado;
    private String mensajeAlerta; 
}