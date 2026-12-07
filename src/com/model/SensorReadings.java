package com.model;

import java.math.BigDecimal;
import java.sql.Timestamp;
public class SensorReadings {
    private int readingId;
    private BigDecimal metricType;
    private BigDecimal energyKwh;
    private Timestamp recordedAt;
    private Devices device;
    public SensorReadings() {
    }
    public SensorReadings(int readingId, int deviceId, BigDecimal metricType, BigDecimal energyKwh,
            Timestamp recordedAt, Devices device) {
        this.readingId = readingId;
        this.metricType = metricType;
        this.energyKwh = energyKwh;
        this.recordedAt = recordedAt;
        this.device = device;
    }
    public int getReadingId() {
        return readingId;
    }
    public void setReadingId(int readingId) {
        this.readingId = readingId;
    }
    public BigDecimal getMetricType() {
        return metricType;
    }
    public void setMetricType(BigDecimal metricType) {
        this.metricType = metricType;
    }
    public BigDecimal getEnergyKwh() {
        return energyKwh;
    }
    public void setEnergyKwh(BigDecimal energyKwh) {
        this.energyKwh = energyKwh;
    }
    public Timestamp getRecordedAt() {
        return recordedAt;
    }
    public void setRecordedAt(Timestamp recordedAt) {
        this.recordedAt = recordedAt;
    }
    public Devices getDevice() {
        return device;
    }
    public void setDevice(Devices device) {
        this.device = device;
    }
    @Override
    public String toString() {
        return "SensorReadings [readingId=" + readingId +  ", metricType=" + metricType
                + ", energyKwh=" + energyKwh + ", recordedAt=" + recordedAt + ", device=" + device + "]";
    }
    

    
}
