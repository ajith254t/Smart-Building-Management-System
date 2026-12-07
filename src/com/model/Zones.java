package com.model;

import java.math.BigDecimal;

public class Zones {
    private int zoneId;
    private int buildingId;
    private String name;
    private BigDecimal tariffPerKwh;
    public Zones() {
    }
    public Zones(int zoneId, int buildingId, String name, BigDecimal tariffPerKwh) {
        this.zoneId = zoneId;
        this.buildingId = buildingId;
        this.name = name;
        this.tariffPerKwh = tariffPerKwh;
    }
    public int getZoneId() {
        return zoneId;
    }
    public void setZoneId(int zoneId) {
        this.zoneId = zoneId;
    }
    public int getBuildingId() {
        return buildingId;
    }
    public void setBuildingId(int buildingId) {
        this.buildingId = buildingId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public BigDecimal getTariffPerKwh() {
        return tariffPerKwh;
    }
    public void setTariffPerKwh(BigDecimal tariffPerKwh) {
        this.tariffPerKwh = tariffPerKwh;
    }
    @Override
    public String toString() {
        return "Zones [zoneId=" + zoneId + ", buildingId=" + buildingId + ", name=" + name + ", tariffPerKwh="
                + tariffPerKwh + "]";
    }
    


    
}
