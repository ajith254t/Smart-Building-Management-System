package com.controller;

import com.dao.CompleteWorkOrderDao;
import com.dao.ViewAssignedWorkDao;
import com.dao.impl.CompleteWorkOrderDaoImpl;
import com.dao.impl.ViewAssignedWorkDaoImpl;
import com.repository.techmenurepository.CompleteWorkOrderRepository;
import com.repository.techmenurepository.ViewAssignedWorkRepository;
import com.repository.techmenurepository.ViewAssignedWorkRepository.AssignedWorkRow;
import java.util.List;
import java.util.Scanner;

public class TechnicianController {

     Scanner sc = new Scanner(System.in);
     ViewAssignedWorkDao viewAssignedWorkDao = new ViewAssignedWorkDaoImpl(new ViewAssignedWorkRepository());
     CompleteWorkOrderDao completeWorkOrderDao =new CompleteWorkOrderDaoImpl(new CompleteWorkOrderRepository());
    private String loggedInUsername;

    public TechnicianController() {
    }

    public TechnicianController(String loggedInUsername) {
        this.loggedInUsername = loggedInUsername;
    }

    public void setLoggedInUsername(String loggedInUsername) {
        this.loggedInUsername = loggedInUsername;
    }

    public void process(String username) {
        this.loggedInUsername = username;
        process();
    }

    public void process() {
        while (true) {
            IO.println("----------TECHNICIAN------------");
            IO.println("1 to View Assigned Work");
            IO.println("2 to Complete / Close Work Order");
            IO.println("0 to Logout");
            IO.println("--------------------------------");

            int choice = sc.nextInt();
            sc.nextLine();
            if (choice == 0) {
                break;
            }

            switch (choice) {
                case 1 -> viewAssignedWork();
                case 2 -> completeWorkOrder();
                default -> IO.println("Invalid input, try again");
            }
        }
    }

    public void viewAssignedWork() {
        try {
            int technicianId = viewAssignedWorkDao.resolveTechnicianId(loggedInUsername);
            List<AssignedWorkRow> orders = viewAssignedWorkDao.viewAssignedWork(technicianId);

            IO.println("----------ASSIGNED WORK (Technician #" + technicianId + ")----------");
            if (orders.isEmpty()) {
                IO.println("No assigned work orders right now.");
                return;
            }

            for (AssignedWorkRow row : orders) {
                IO.println("Order ID: " + row.orderId
                        + " | Device: #" + row.deviceId + " (" + row.deviceName + ")"
                        + " | Status: " + row.status
                        + " | Issue: " + row.issueDesc
                        + " | Created: " + row.createdAt);
            }
        } catch ( RuntimeException e) {
            IO.println("Failed to load assigned work: " + e.getMessage());
        }
    }
    public void completeWorkOrder() {
    try {
        int technicianId = viewAssignedWorkDao.resolveTechnicianId(loggedInUsername);
        IO.println("Enter Work Order ID to complete/close:");
        int orderId = sc.nextInt();
        sc.nextLine();

        completeWorkOrderDao.completeWorkOrder(orderId, technicianId);
        IO.println("Work Order #" + orderId + " closed successfully by Technician #" + technicianId + ".");
    } catch (RuntimeException e) {
        IO.println("Failed to close work order: " + e.getMessage());
    }
}
}