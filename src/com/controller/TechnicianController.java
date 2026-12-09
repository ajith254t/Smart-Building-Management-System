package com.controller;

import java.util.Scanner;

public class TechnicianController {
    private final Scanner sc = new Scanner(System.in);

    public void process(String username) {
        while (true) {
            IO.println("--------TECHNICIAN (" + username + ")--------");
            IO.println("1 to View Unfinished Work Orders");
            IO.println("2 to Complete Work Order");
            IO.println("0 to Logout");
            IO.println("--------------------------------------------");

            int choice = sc.nextInt();
            sc.nextLine();
            if (choice == 0) {
                break;
            }

            switch (choice) {
                case 1 -> IO.println("View Unfinished Work Orders selected");
                case 2 -> IO.println("Complete Work Order selected");
                default -> IO.println("Invalid input, try again");
            }
        }
    }
}