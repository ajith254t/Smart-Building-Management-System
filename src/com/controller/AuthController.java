package com.controller;

import com.dao.AuthDao;
import com.dao.impl.AuthDaoImpl;
import com.enums.Role;
import com.exception.InvalidCredentialsException;
import com.exception.RegistrationException;
import com.repository.AuthRepository;
import java.util.Scanner;

public class AuthController {

    private final AuthDao authDao = new AuthDaoImpl(new AuthRepository());
    private final Scanner sc = new Scanner(System.in);
    private final AdminController adminController = new AdminController();
    private final TechnicianController technicianController = new TechnicianController();

    public void displayMenu() {
        IO.println("----------LOGIN------------");
        IO.println("1 to Login");
        IO.println("2 to SignUp");
        IO.println("0 to Exit");
        IO.println("---------------------------");
    }

    public void login() {
        IO.println("Enter username:");
        String username = sc.nextLine().trim();

        IO.println("Enter password:");
        String password = sc.nextLine();

        try {
            Role role = authDao.login(username, password);
            IO.println("Welcome " + username + " (" + role + ")");

            switch (role) {
                case ADMIN -> adminController.process();
                case TECHNICIAN -> technicianController.process(username);
            }
        } catch (InvalidCredentialsException e) {
            IO.println("Login failed: " + e.getMessage());
        }
    }
    public void signUp() {
        IO.println("Enter new username:");
        String username = sc.nextLine().trim();

        IO.println("Set the password:");
        String password = sc.nextLine();

        IO.println("Select role:");
        IO.println("1 to ADMIN");
        IO.println("2 to TECHNICIAN");
        String roleChoice = sc.nextLine().trim();

        Role role;
        switch (roleChoice) {
            case "1" -> role = Role.ADMIN;
            case "2" -> role = Role.TECHNICIAN;
            default -> {
                IO.println("Invalid role selection. Choose 1 for ADMIN or 2 for TECHNICIAN.");
                return;
            }
        }

        try {
            authDao.signUp(username, password, role);
            IO.println("SignUp successful! Account created for " + username + " as " + role + ".");
        } catch (RegistrationException e) {
            IO.println("SignUp failed: " + e.getMessage());
        }
    }
}