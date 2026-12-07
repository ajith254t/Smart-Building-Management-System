package com.model;

public class Building {
    private int buildingId;
    private String name;
    private String location;
    public Building() {
    }
    public Building(int buildingId, String name, String location) {
        this.buildingId = buildingId;
        this.name = name;
        this.location = location;
    }
    public int getBuildingId() {
        return buildingId;
    }
    public void setBuildingId(int buildingId) {
        this.buildingId = buildingId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }
    @Override
    public String toString() {
        return "Building [buildingId=" + buildingId + ", name=" + name + ", location=" + location + "]";
    }
    

}
