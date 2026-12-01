package com.pluralsight;

import java.util.Scanner;

public abstract class UserInterface {
    private Order order;

    public void displayHomeScreen() {
        Scanner scanner = new Scanner(System.in);
        int input;

        do {
            System.out.println("Welcome to TACO-licious! Please enter a number to select an option:");
            System.out.println("1) New order");
            System.out.println("0) Exit");
            input = scanner.nextInt();

            if (input == 1) {
                displayOrderScreen();
            } else if (input == 0) {
                System.out.println("Thank you for visiting TACO-licious today!");
            } else {
                System.out.println("Invalid input. Please enter a number.");
            }
        } while(input != 0);

    }

    public void displayOrderScreen() {
        System.out.println("testing testing 123");
        // Start by displaying items currently in order
    }
}
