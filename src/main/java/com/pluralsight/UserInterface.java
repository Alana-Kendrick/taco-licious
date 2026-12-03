package com.pluralsight;

import java.util.Scanner;

public class UserInterface {
    private Order order;
    private Scanner scanner;

    public UserInterface() {
        scanner = new Scanner(System.in);
    }

    public void displayHomeScreen() {
        int input;

        do {
            System.out.println("Welcome to TACO-licious! Please enter a number to select an option:");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            input = scanner.nextInt();

            if (input == 1) {
                order = new Order();
                displayOrderScreen();
            } else if (input == 0) {
                System.out.println("Thank you for visiting TACO-licious!");
            } else {
                System.out.println("Invalid input. Please enter a number.");
            }
        } while(input != 0);
    }

    public void displayOrderScreen() {
        int input;

        do {
            System.out.println(" ");
            System.out.println("My order");
            System.out.println("==========================");
            System.out.println(order);
            System.out.println(" ");
            System.out.println("Please enter a number to select an option:");
            System.out.println("1) Add Taco");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Chips & Salsa");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            System.out.println(" ");
            input = scanner.nextInt();
            scanner.nextLine();

            switch(input) {
                case 1 -> addTaco();
                case 2 -> addDrink();
                case 3 -> addChipsAndSalsa();
                case 4 -> checkout();
            }
        } while (input != 0 && input != 4);

    }

    public void addTaco() {
        System.out.print("Select your shell: ");
        String shell = scanner.nextLine();
        System.out.println("Taco size: ");
        String tacoSize = scanner.nextLine();
        System.out.println("Would you like to add toppings?");
        System.out.println("1) Add Meat");
    }

    public void addDrink() {
        System.out.print("Drink flavor: ");
        String flavor = scanner.nextLine();
        System.out.print("Drink size: ");
        String drinkSize = scanner.nextLine();
        order.addItem(new Drink(flavor, drinkSize));
    }

    public void addChipsAndSalsa() {
        System.out.print("Salsa type: ");
        order.addItem(new ChipsAndSalsa(scanner.nextLine()));
    }

    public void checkout() {
        System.out.println(order);
    }
}