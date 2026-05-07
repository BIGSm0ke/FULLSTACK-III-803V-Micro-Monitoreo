package com.microservicio.monitoreo.dto;

import java.util.Map;

public class StatsResponse {

    private long total;
    private long active;
    private Map<String, Long> bySeverity;
    private Map<String, Long> byType;

    public StatsResponse() {}

    public StatsResponse(long total, long active, Map<String, Long> bySeverity, Map<String, Long> byType) {
        this.total = total;
        this.active = active;
        this.bySeverity = bySeverity;
        this.byType = byType;
    }

    public long getTotal() { return total; }
    public long getActive() { return active; }
    public Map<String, Long> getBySeverity() { return bySeverity; }
    public Map<String, Long> getByType() { return byType; }
}
