package com.dao.impl;

import com.dao.AlertDao;
import com.repository.AlertRepository;

public class AlertDaoImpl implements AlertDao {

    private final AlertRepository alertRepository;

    public AlertDaoImpl(AlertRepository alertRepository) {
        this.alertRepository = alertRepository;
    }

    @Override
    public void raiseAlert(int deviceId, String message) {
        if (deviceId <= 0) {
            throw new IllegalArgumentException("Device ID must be positive");
        }
        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("Alert message cannot be empty");
        }
        alertRepository.raiseAlert(deviceId, message.trim());
    }
}