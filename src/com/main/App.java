package com.main;

import com.controller.AuthController;
import com.dao.AuthDao;
import com.dao.impl.AuthDaoImpl;
import com.enums.Role;
import com.repository.AuthRepository;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AuthRepository authRepository = new AuthRepository();
        AuthDao authDao = new AuthDaoImpl(authRepository);
        AuthController authController = new AuthController(authDao);

        boolean running = true;
        while (running) {
            System.out.println("\n=== SMART BUILDING ENERGY SYSTEM ===");
            System.out.println("1. Login");
            System.out.println("2. Sign Up");
            System.out.println("3. Exit");
            System.out.print("Select option: ");

            String option = scanner.nextLine().trim();

            switch (option) {
                case "1" -> {
                    Role loggedInRole = authController.handleLogin(scanner);
                    if (loggedInRole != null) {
                        switch (loggedInRole) {
                            case ADMIN -> runAdminMenu(scanner);
                            case TECHNICIAN -> runTechnicianMenu(scanner);
                        }
                    }
                }
                case "2" -> authController.handleSignup(scanner);
                case "3" -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static void runAdminMenu(Scanner scanner) {
        boolean active = true;
        while (active) {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. View Building Energy");
            System.out.println("2. Log Sensor Reading");
            System.out.println("3. Logout");
            System.out.print("Choose: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> System.out.println("Selected admin option: View Building Energy");
                case "2" -> System.out.println("Selected admin option: Log Sensor Reading");
                case "3" -> {
                    System.out.println("Logged out.");
                    active = false;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void runTechnicianMenu(Scanner scanner) {
        boolean active = true;
        while (active) {
            System.out.println("\n--- TECHNICIAN MENU ---");
            System.out.println("1. View Assigned Work Orders");
            System.out.println("2. Complete Work Order");
            System.out.println("3. Logout");
            System.out.print("Choose: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> System.out.println("Selected technician option: View Assigned Work Orders");
                case "2" -> System.out.println("Selected technician option: Complete Work Order");
                case "3" -> {
                    System.out.println("Logged out.");
                    active = false;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }
}