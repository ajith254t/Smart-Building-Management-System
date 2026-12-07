package com.model;

public class Technicians {
    private int technicianId;
    private String name;
    private String specialty;
    private boolean available;
    public Technicians() {
    }
    public Technicians(int technicianId, String name, String specialty, boolean available) {
        this.technicianId = technicianId;
        this.name = name;
        this.specialty = specialty;
        this.available = available;
    }
    public int getTechnicianId() {
        return technicianId;
    }
    public void setTechnicianId(int technicianId) {
        this.technicianId = technicianId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getSpecialty() {
        return specialty;
    }
    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }
    public boolean isAvailable() {
        return available;
    }
    public void setAvailable(boolean available) {
        this.available = available;
    }
    @Override
    public String toString() {
        return "Technicians [technicianId=" + technicianId + ", name=" + name + ", specialty=" + specialty
                + ", available=" + available + "]";
    }
    
}
