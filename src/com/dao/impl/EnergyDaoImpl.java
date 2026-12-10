package com.dao.impl;

import com.dao.EnergyDao;
import com.repository.EnergyRepository;

public class EnergyDaoImpl implements EnergyDao {

    private final EnergyRepository energyRepository;

    public EnergyDaoImpl(EnergyRepository energyRepository) {
        this.energyRepository = energyRepository;
    }

    @Override
    public void viewAllBuildingsEnergy() {
        energyRepository.printAllBuildingsEnergy();
    }

    @Override
    public void viewBuildingEnergyById(int buildingId) {
        if (buildingId <= 0) {
            throw new IllegalArgumentException("Building ID must be positive");
        }
        energyRepository.printBuildingEnergyById(buildingId);
    }

    @Override
    public void viewAllZonesEnergy() {
        energyRepository.printAllZonesEnergy();
    }

    @Override
    public void viewZoneEnergyById(int zoneId) {
        if (zoneId <= 0) {
            throw new IllegalArgumentException("Zone ID must be positive");
        }
        energyRepository.printZoneEnergyById(zoneId);
    }
}