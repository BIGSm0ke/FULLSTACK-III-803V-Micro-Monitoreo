package com.microservicio.monitoreo.dto;

import com.microservicio.monitoreo.model.Monitoreo;
import java.time.format.DateTimeFormatter;

public class MonitoreoResponse {

    private Long id;
    private Double lat;
    private Double lng;
    private String severity;
    private String fireType;
    private String visible;
    private String address;
    private String name;
    private String phone;
    private String timestamp;
    private String status;
    private String statusHistory;

    public MonitoreoResponse() {}

    public static MonitoreoResponse fromEntity(Monitoreo entity) {
        MonitoreoResponse dto = new MonitoreoResponse();
        dto.id = entity.getId();
        dto.lat = entity.getLat();
        dto.lng = entity.getLng();
        dto.severity = entity.getSeverity();
        dto.fireType = entity.getFireType();
        dto.visible = entity.getVisible();
        dto.address = entity.getAddress();
        dto.name = entity.getName();
        dto.phone = entity.getPhone();
        dto.timestamp = entity.getTimestamp() != null
                ? entity.getTimestamp().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
                : null;
        dto.status = entity.getStatus();
        dto.statusHistory = entity.getStatusHistory();
        return dto;
    }

    public Long getId() { return id; }
    public Double getLat() { return lat; }
    public Double getLng() { return lng; }
    public String getSeverity() { return severity; }
    public String getFireType() { return fireType; }
    public String getVisible() { return visible; }
    public String getAddress() { return address; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getTimestamp() { return timestamp; }
    public String getStatus() { return status; }
    public String getStatusHistory() { return statusHistory; }
}
