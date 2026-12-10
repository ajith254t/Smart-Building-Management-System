package com.dao.impl;

import com.dao.SensorReadingDao;
import com.repository.SensorReadingRepository;
import java.math.BigDecimal;

public class SensorReadingDaoImpl implements SensorReadingDao {

    private final SensorReadingRepository sensorReadingRepository;

    public SensorReadingDaoImpl(SensorReadingRepository sensorReadingRepository) {
        this.sensorReadingRepository = sensorReadingRepository;
    }

    @Override
    public boolean logSensorReading(int deviceId, BigDecimal metricType, BigDecimal energyKwh) {
        if (deviceId <= 0) {
            throw new IllegalArgumentException("Device ID must be positive");
        }
        if (metricType == null || metricType.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Metric value must be zero or greater");
        }
        if (energyKwh == null || energyKwh.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Energy (kWh) must be zero or greater");
        }
        return sensorReadingRepository.logSensorReading(deviceId, metricType, energyKwh);
    }
}