package com.microservicio.monitoreo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "monitoreo")
public class Monitoreo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Double lat;

    @Column(nullable = false)
    private Double lng;

    @Column(nullable = false)
    private String severity;

    @Column(nullable = false)
    private String fireType;

    @Column(nullable = false)
    private String visible;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String address;

    @Column(nullable = false)
    private String name;

    private String phone;

    @Column(nullable = false)
    private LocalDateTime timestamp;

    @Column(nullable = false)
    private String status;

    @Column(columnDefinition = "TEXT")
    private String statusHistory;

    private Long reporteId;

    public Monitoreo() {}

    public Monitoreo(Double lat, Double lng, String severity, String fireType, String visible,
                     String address, String name, String phone, String status, String statusHistory) {
        this.lat = lat;
        this.lng = lng;
        this.severity = severity;
        this.fireType = fireType;
        this.visible = visible;
        this.address = address;
        this.name = name;
        this.phone = phone;
        this.timestamp = LocalDateTime.now();
        this.status = status;
        this.statusHistory = statusHistory;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Double getLat() { return lat; }
    public void setLat(Double lat) { this.lat = lat; }

    public Double getLng() { return lng; }
    public void setLng(Double lng) { this.lng = lng; }

    public String getSeverity() { return severity; }
    public void setSeverity(String severity) { this.severity = severity; }

    public String getFireType() { return fireType; }
    public void setFireType(String fireType) { this.fireType = fireType; }

    public String getVisible() { return visible; }
    public void setVisible(String visible) { this.visible = visible; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getStatusHistory() { return statusHistory; }
    public void setStatusHistory(String statusHistory) { this.statusHistory = statusHistory; }

    public Long getReporteId() { return reporteId; }
    public void setReporteId(Long reporteId) { this.reporteId = reporteId; }
}
