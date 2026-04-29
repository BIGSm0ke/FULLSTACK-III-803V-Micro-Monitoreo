package com.microservicio.monitoreo.repository;

import com.microservicio.monitoreo.model.Incendio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IncendioRepository extends JpaRepository<Incendio, Long> {
}