package com.model;
import java.sql.Timestamp;
public class Alerts {

    private int alertId;
    private String message;
    private boolean resolved;
    private Timestamp createdAt;
    private Devices device;
    private ThresholdRules thresholdRule;
    private SensorReadings sensorReading;
    public Alerts() {
    }
    public Alerts(int alertId, int deviceId, Integer thresholdRulesRuleId, Integer readingId, String message,
            boolean resolved, Timestamp createdAt, Devices device, ThresholdRules thresholdRule,
            SensorReadings sensorReading) {
        this.alertId = alertId;
        this.message = message;
        this.resolved = resolved;
        this.createdAt = createdAt;
        this.device = device;
        this.thresholdRule = thresholdRule;
        this.sensorReading = sensorReading;
    }
    public int getAlertId() {
        return alertId;
    }
    public void setAlertId(int alertId) {
        this.alertId = alertId;
    }
    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
    public boolean isResolved() {
        return resolved;
    }
    public void setResolved(boolean resolved) {
        this.resolved = resolved;
    }
    public Timestamp getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
    public Devices getDevice() {
        return device;
    }
    public void setDevice(Devices device) {
        this.device = device;
    }
    public ThresholdRules getThresholdRule() {
        return thresholdRule;
    }
    public void setThresholdRule(ThresholdRules thresholdRule) {
        this.thresholdRule = thresholdRule;
    }
    public SensorReadings getSensorReading() {
        return sensorReading;
    }
    public void setSensorReading(SensorReadings sensorReading) {
        this.sensorReading = sensorReading;
    }
    @Override
    public String toString() {
        return "Alerts [alertId=" + alertId  + ", message=" + message + ", resolved=" + resolved
                + ", createdAt=" + createdAt + ", device=" + device + ", thresholdRule=" + thresholdRule
                + ", sensorReading=" + sensorReading + "]";
    }
    
    
}
