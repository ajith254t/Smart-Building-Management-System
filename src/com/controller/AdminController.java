package com.controller;

import java.util.Scanner;

public class AdminController {
    private final Scanner sc = new Scanner(System.in);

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
                case 1 -> IO.println("Raise Alert selected");
                case 2 -> IO.println("Assign Work Order selected");
                case 3 -> IO.println("Log Sensor Reading selected");
                case 4 -> IO.println("View Building Energy selected");
                default -> IO.println("Invalid input, try again");
            }
        }
    }
}