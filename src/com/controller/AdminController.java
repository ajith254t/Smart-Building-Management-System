package com.controller;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

import com.dao.AlertDao;
import com.dao.EnergyDao;
import com.dao.SensorReadingDao;
import com.dao.TechnicianDao;
import com.dao.WorkOrderDao;
import com.dao.DeviceDao;
import com.dao.impl.AlertDaoImpl;
import com.dao.impl.WorkOrderDaoImpl;
import com.model.Devices;
import com.model.Technicians;
import com.repository.AlertRepository;
import com.repository.DeviceRepository;
import com.repository.WorkOrderRepository;
import com.dao.impl.SensorReadingDaoImpl;
import com.dao.impl.TechnicianDaoImpl;
import com.repository.SensorReadingRepository;
import com.repository.TechnicianRepository;
import com.dao.impl.EnergyDaoImpl;
import com.dao.impl.DeviceDaoImpl;
import com.repository.EnergyRepository;
public class AdminController {
    Scanner sc = new Scanner(System.in);
    AlertDao alertDao = new AlertDaoImpl(new AlertRepository());
    WorkOrderDao workOrderDao = new WorkOrderDaoImpl(new WorkOrderRepository());
    SensorReadingDao sensorReadingDao = new SensorReadingDaoImpl(new SensorReadingRepository());
    EnergyDao energyDao = new EnergyDaoImpl(new EnergyRepository());
    DeviceDao deviceDao = new DeviceDaoImpl(new DeviceRepository());
    TechnicianDao technicianDao = new TechnicianDaoImpl(new TechnicianRepository());
    public void process() {
        while (true) {
            IO.println("----------ADMIN------------");
            IO.println("1 to Raise Alert");
            IO.println("2 to Assign Work Order");
            IO.println("3 to Log Sensor Reading");
            IO.println("4 to View Building Energy");
            IO.println("5 to View All Devices");
            IO.println("6 to View All Technicians ");
            IO.println("0 to Logout");
            IO.println("---------------------------");

            int choice = sc.nextInt();
            sc.nextLine();
            if (choice == 0) {
                break;

            }

            switch (choice) {
                case 1 -> raiseAlert();
                case 2 -> assignWorkOrder();
                case 3 -> logSensorReading();
                case 4 ->viewBuildingEnergy();
                case 5 -> viewAllDevices();
                case 6 -> viewAllTechnicians();
                default -> IO.println("Invalid input, try again");
            }
        }
    }
    public void raiseAlert() {
        IO.println("Enter Device ID (e.g., 2 for Freeze Cooling Unit):");
        int deviceId = sc.nextInt();
        sc.nextLine();

        IO.println("Enter alert message:");
        String message = sc.nextLine();

        try {
            alertDao.raiseAlert(deviceId, message);
            IO.println("Alert raised successfully for Device ID " + deviceId + ".");
        } catch ( RuntimeException e) {
            IO.println("Failed to raise alert: " + e.getMessage());
        }
    }


    public void assignWorkOrder() {
        IO.println("Enter Alert ID:");
        int alertId = sc.nextInt();
        sc.nextLine();

        IO.println("Enter Technician ID:");
        int technicianId = sc.nextInt();
        sc.nextLine();

        IO.println("Enter issue description (or press Enter to use alert message):");
        String issueDesc = sc.nextLine();

        try {
            workOrderDao.assignWorkOrder(alertId, technicianId, issueDesc);
            IO.println("Work order assigned for Alert ID " + alertId + " to Technician ID " + technicianId + ".");
        } catch (RuntimeException e) {
            IO.println("Failed to assign work order: " + e.getMessage());
        }
    }

    public void logSensorReading() {
        IO.println("Enter Device ID:");
        int deviceId = sc.nextInt();
        sc.nextLine();

        IO.println("Enter metric value (e.g., 55.0):");
        String metricInput = sc.nextLine().trim();

        IO.println("Enter energy in kWh (e.g., 12.5):");
        String energyInput = sc.nextLine().trim();

        try {
            BigDecimal metricType = new BigDecimal(metricInput);
            BigDecimal energyKwh = new BigDecimal(energyInput);

            boolean alertRaised = sensorReadingDao.logSensorReading(deviceId, metricType, energyKwh);
            IO.println("Sensor reading logged for Device ID " + deviceId + ".");
            if (alertRaised) {
                IO.println("Threshold breached: an alert was automatically raised!");
            }
        } catch (NumberFormatException e) {
            IO.println("Invalid number format. Please enter numeric values.");
        } catch ( RuntimeException e) {
            IO.println("Failed to log sensor reading: " + e.getMessage());
        }
    }

    public void viewBuildingEnergy() {
        while (true) {
            IO.println("------ENERGY VIEW------");
            IO.println("1 for Building Energy");
            IO.println("2 for Zone Energy");
            IO.println("0 to Back");
            IO.println("-----------------------");

            int scope = sc.nextInt();
            sc.nextLine();
            if (scope == 0) {
                break;
            }

            switch (scope) {
                case 1 -> buildingEnergyMenu();
                case 2 -> zoneEnergyMenu();
                default -> IO.println("Invalid input, try again");
            }
        }
    }

    private void buildingEnergyMenu() {
        IO.println("1 for All Buildings Total");
        IO.println("2 for Individual Building (by ID)");
        int mode = sc.nextInt();
        sc.nextLine();

        try {
            switch (mode) {
                case 1 -> energyDao.viewAllBuildingsEnergy();
                case 2 -> {
                    IO.println("Enter Building ID:");
                    int buildingId = sc.nextInt();
                    sc.nextLine();
                    energyDao.viewBuildingEnergyById(buildingId);
                }
                default -> IO.println("Invalid option");
            }
        } catch (RuntimeException e) {
            IO.println("Error: " + e.getMessage());
        }
    }

    private void zoneEnergyMenu() {
        IO.println("1 for All Zones Total");
        IO.println("2 for Individual Zone (by ID)");
        int mode = sc.nextInt();
        sc.nextLine();

        try {
            switch (mode) {
                case 1 -> energyDao.viewAllZonesEnergy();
                case 2 -> {
                    IO.println("Enter Zone ID:");
                    int zoneId = sc.nextInt();
                    sc.nextLine();
                    energyDao.viewZoneEnergyById(zoneId);
                }
                default -> IO.println("Invalid option");
            }
        } catch ( RuntimeException e) {
            IO.println("Error: " + e.getMessage());
        }
    }
    public void viewAllDevices() {
    try {
        List<Devices> devices = deviceDao.getAllDevices();
        IO.println("----------ALL DEVICES------------");
        if (devices.isEmpty()) {
            IO.println("No devices found.");
            return;
        }
        for (Devices d : devices) {
            String zoneName = (d.getZone() != null && d.getZone().getName() != null)
                    ? d.getZone().getName()
                    : "N/A";
            IO.println("ID: " + d.getDeviceId()
                    + " | Name: " + d.getName()
                    + " | Type: " + d.getDeviceType()
                    + " | Status: " + d.getStatus()
                    + " | Zone ID: " + (d.getZone() != null ? d.getZone().getZoneId() : 0)
                    + " (" + zoneName + ")");
        }
    } catch (RuntimeException e) {
        IO.println("Failed to load devices: " + e.getMessage());
    }
}


 public void viewAllTechnicians() {
    try {
        List<Technicians> technicians = technicianDao.getAllTechnicians();
        IO.println("----------ALL TECHNICIANS------------");
        if (technicians.isEmpty()) {
            IO.println("No technicians found.");
            return;
        }
        for (Technicians t : technicians) {
            String availabilityLabel = t.isAvailable() ? "Available (1)" : "Busy (0)";
            IO.println("ID: " + t.getTechnicianId()
                    + " | Name: " + t.getName()
                    + " | Specialty: " + t.getSpecialty()
                    + " | Status: " + availabilityLabel);
        }
    } catch (RuntimeException e) {
        IO.println("Failed to load technicians: " + e.getMessage());
    }
}
}