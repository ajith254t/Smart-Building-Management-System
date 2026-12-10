package com.dao;

import java.math.BigDecimal;

public interface SensorReadingDao {
    boolean logSensorReading(int deviceId, BigDecimal metricType, BigDecimal energyKwh);
}