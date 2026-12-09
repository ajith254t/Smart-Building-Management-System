package com.dao;

public interface AlertDao {
    void raiseAlert(int deviceId, String message);
}