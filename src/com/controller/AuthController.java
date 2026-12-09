package com.controller;

import com.dao.AuthDao;
import com.enums.Role;
import com.exception.InvalidCredentialsException;
import com.exception.RegistrationException;

import java.util.Scanner;

public class AuthController {

    private final AuthDao authDao;

    public AuthController(AuthDao authDao) {
        this.authDao = authDao;
    }

    public Role handleLogin(Scanner scanner) {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        try {
            Role role = authDao.login(username, password);
            System.out.println("Login successful! Logged in as " + role);
            return role;
        } catch (InvalidCredentialsException e) {
            System.out.println("Login failed: " + e.getMessage());
            return null;
        }
    }
    public void handleSignup(Scanner scanner) {
        System.out.print("Enter new username: ");
        String username = scanner.nextLine();

        System.out.print("Enter password (min 4 chars): ");
        String password = scanner.nextLine();

        System.out.println("Select role: 1. ADMIN | 2. TECHNICIAN");
        System.out.print("Choice: ");
        String roleChoice = scanner.nextLine().trim();

        Role role;
        if ("1".equals(roleChoice)) {
            role = Role.ADMIN;
        } else if ("2".equals(roleChoice)) {
            role = Role.TECHNICIAN;
        } else {
            System.out.println("Signup failed: Invalid role selection.");
            return;
        }

        try {
            authDao.signup(username, password, role);
            System.out.println("Signup successful! You can now log in as " + role + ".");
        } catch (RegistrationException e) {
            System.out.println("Signup failed: " + e.getMessage());
        }
    }
}