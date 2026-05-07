package com.microservicio.monitoreo.repository;

import com.microservicio.monitoreo.model.Monitoreo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MonitoreoRepository extends JpaRepository<Monitoreo, Long> {

    List<Monitoreo> findByStatusNot(String status);

    List<Monitoreo> findBySeverity(String severity);

    List<Monitoreo> findByFireType(String fireType);

    @Query("SELECT m.severity, COUNT(m) FROM Monitoreo m WHERE m.status <> 'controlado' GROUP BY m.severity")
    List<Object[]> countActiveBySeverity();

    @Query("SELECT m.fireType, COUNT(m) FROM Monitoreo m WHERE m.status <> 'controlado' GROUP BY m.fireType")
    List<Object[]> countActiveByType();

    long countByStatusNot(String status);
}
