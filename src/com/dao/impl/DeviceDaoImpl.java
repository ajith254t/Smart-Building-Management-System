package com.dao.impl;

import com.dao.DeviceDao;
import com.model.Devices;
import com.repository.DeviceRepository;
import java.util.List;

public class DeviceDaoImpl implements DeviceDao {

    private final DeviceRepository deviceRepository;

    public DeviceDaoImpl(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    @Override
    public List<Devices> getAllDevices() {
        return deviceRepository.findAllDevices();
    }
}