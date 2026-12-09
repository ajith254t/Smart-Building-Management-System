package com.controller;

import java.util.Scanner;

import com.dao.AlertDao;
import com.dao.WorkOrderDao;
import com.dao.impl.AlertDaoImpl;
import com.dao.impl.WorkOrderDaoImpl;
import com.repository.AlertRepository;
import com.repository.WorkOrderRepository;

public class AdminController {
    Scanner sc = new Scanner(System.in);
    AlertDao alertDao = new AlertDaoImpl(new AlertRepository());
    WorkOrderDao workOrderDao = new WorkOrderDaoImpl(new WorkOrderRepository());
    public void process() {
        while (true) {
            IO.println("----------ADMIN------------");
            IO.println("1 to Raise Alert");
            IO.println("2 to Assign Work Order");
            IO.println("3 to Log Sensor Reading");
            IO.println("4 to View Building Energy");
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
                case 3 -> IO.println("Log Sensor Reading selected");
                case 4 -> IO.println("View Building Energy selected");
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
}