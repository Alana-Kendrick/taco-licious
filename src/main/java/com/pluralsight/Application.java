package com.pluralsight;

public class Application {
    public static void main(String[] args) {
        UserInterface test = new UserInterface() {
            @Override
            public void displayHomeScreen() {
                super.displayHomeScreen();
            }

            @Override
            public void displayOrderScreen() {
                super.displayOrderScreen();
            }
        };

        test.displayHomeScreen();
    }
}
