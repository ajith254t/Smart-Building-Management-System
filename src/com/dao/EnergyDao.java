package com.dao;

public interface EnergyDao {
    void viewAllBuildingsEnergy();
    void viewBuildingEnergyById(int buildingId);
    void viewAllZonesEnergy();
    void viewZoneEnergyById(int zoneId);
}