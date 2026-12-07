package com.model;

public class Devices {
    private int deviceId;
    private String name;
    private String deviceType;
    private String status;
    private Zones zone;
    public Devices() {
    }
    public Devices(int deviceId, int zoneId, String name, String deviceType, String status, Zones zone) {
        this.deviceId = deviceId;
       
        this.name = name;
        this.deviceType = deviceType;
        this.status = status;
        this.zone = zone;
    }
    public int getDeviceId() {
        return deviceId;
    }
    public void setDeviceId(int deviceId) {
        this.deviceId = deviceId;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDeviceType() {
        return deviceType;
    }
    public void setDeviceType(String deviceType) {
        this.deviceType = deviceType;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public Zones getZone() {
        return zone;
    }
    public void setZone(Zones zone) {
        this.zone = zone;
    }
    @Override
    public String toString() {
        return "Devices [deviceId=" + deviceId + ", name=" + name + ", deviceType=" + deviceType
                + ", status=" + status + ", zone=" + zone + "]";
    }
    

}
