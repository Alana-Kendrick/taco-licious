package com.pluralsight;

import java.util.Scanner;

public abstract class UserInterface {
    private static Order order;

    public static void main(String[] args) {
        displayHomeScreen();
    }

    public static void displayHomeScreen() {
        Scanner scanner = new Scanner(System.in);
        int input;

        do {
            System.out.println("Welcome to TACO-licious! Please enter a number to select an option:");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            input = scanner.nextInt();

            if (input == 1) {
                order = new Order();
                displayOrderScreen(scanner);
            } else if (input == 0) {
                System.out.println("Thank you for visiting TACO-licious!");
            } else {
                System.out.println("Invalid input. Please enter a number.");
            }
        } while(input != 0);
    }

    public static void displayOrderScreen(Scanner scanner) {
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
                case 1:
                    System.out.print("Select your shell: ");
                    String shell = scanner.nextLine();
                    System.out.println("Taco size: ");
                    String tacoSize = scanner.nextLine();
                    System.out.println("Would you like to add toppings?");
                    System.out.println("1) Add Meat");
                    break;
                case 2:
                    System.out.print("Drink flavor: ");
                    String flavor = scanner.nextLine();
                    System.out.print("Drink size: ");
                    String drinkSize = scanner.nextLine();
                    order.addItem(new Drink(flavor, drinkSize));
                    break;
            }
        } while (input != 0 && input != 4);

    }
}