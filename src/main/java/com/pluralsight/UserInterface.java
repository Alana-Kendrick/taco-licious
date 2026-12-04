package com.pluralsight;

import com.pluralsight.menuitems.ChipsAndSalsa;
import com.pluralsight.menuitems.Drink;
import com.pluralsight.menuitems.Taco;
import com.pluralsight.menuitems.toppings.Cheese;
import com.pluralsight.menuitems.toppings.Meat;
import com.pluralsight.menuitems.toppings.RegularTopping;
import com.pluralsight.menuitems.toppings.Sauce;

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
            scanner.nextLine();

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
            System.out.printf("%n");
            System.out.println("My order");
            System.out.println("==========================");
            System.out.println(order);
            System.out.printf("%n");
            System.out.println("Please enter a number to select an option:");
            System.out.println("1) Add Taco");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Chips & Salsa");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            System.out.printf("%n");
            input = scanner.nextInt();
            scanner.nextLine();

            switch(input) {
                case 1 -> addTaco();
                case 2 -> addDrink();
                case 3 -> addChipsAndSalsa();
                case 4 -> {
                    if (order.isEmpty()) {
                        System.out.println("Error: cannot check out empty order!");
                    } else {
                        checkout();
                        input = 0;
                    }
                }
                case 0 -> System.out.println("Order Canceled.");
                default -> System.out.println("Input error. Please try again!");
            }
        } while (input != 0);

    }

    public void addTaco() {
        System.out.print("Select your shell: ");
        String shell = scanner.nextLine();
        System.out.print("Taco size: ");
        String tacoSize = scanner.nextLine();
        Taco taco = new Taco(shell, tacoSize);
        int input;

        do {
            System.out.printf("%n");
            System.out.println("Add toppings: ");
            System.out.println("1) Add Meat");
            System.out.println("2) Add Cheese");
            System.out.println("3) Add Regular Topping");
            System.out.println("4) Add Sauce");
            System.out.println("0) Done adding toppings");
            input = scanner.nextInt();
            scanner.nextLine();

            switch(input) {
                case 1:
                    System.out.print("What kind of meat would you like? ");
                    String meatName = scanner.nextLine();
                    System.out.print("Extra? ");
                    boolean extraMeat = scanner.nextBoolean();
                    taco.addTopping(new Meat(meatName, extraMeat, tacoSize));
                    break;
                case 2:
                    System.out.print("What kind of cheese would you like? ");
                    String cheeseName = scanner.nextLine();
                    System.out.print("Extra? ");
                    boolean extraCheese = scanner.nextBoolean();
                    taco.addTopping(new Cheese(cheeseName, extraCheese, tacoSize));
                    break;
                case 3:
                    System.out.print("What topping would you like to add? ");
                    taco.addTopping(new RegularTopping(scanner.nextLine()));
                    break;
                case 4:
                    System.out.print("What sauce would you like to add? ");
                    taco.addTopping(new Sauce(scanner.nextLine()));
                    break;
                case 0:
                    continue;
                default:
                    System.out.println("Input error. Please try again!");
            }
        } while (input != 0);

        System.out.print("Would you like the taco/burrito covered in salsa and queso? ");
        taco.setCovered(scanner.nextBoolean());
        order.addItem(taco);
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
        System.out.printf("Total Price: %.2f", order.getTotal());
        System.out.printf("%n");
        System.out.println("1) Confirm");
        System.out.println("0) Cancel");
        int input = scanner.nextInt();
        scanner.nextLine();

        if (1 == input) {
            ReceiptWriter receipt = new ReceiptWriter();
            receipt.saveReceipt(order);
            System.out.println("Checkout complete!");
            System.out.println(" ");
        } else if (0 == input) {
            System.out.println("Order canceled.");
        } else {
            System.out.println("Error! Invalid input.");
        }
    }
}