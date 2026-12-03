package com.pluralsight;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<MenuItem> items;

    public Order() {
        items = new ArrayList<>();
    }

    public void addItem(MenuItem item) {
        items.add(item);
    }

    @Override
    public String toString() {
        System.out.println("Tacos");
        System.out.println("==========================");
        for (MenuItem item : items) {
            if (item instanceof Taco) {
                System.out.println(item);
            }
        }

        System.out.println("Drinks");
        System.out.println("==========================");
        for (MenuItem item : items) {
            if (item instanceof Drink) {
                System.out.println(item);
            }
        }

        System.out.println("Chips & Salsa");
        System.out.println("==========================");
        for (MenuItem item : items) {
            if (item instanceof ChipsAndSalsa) {
                System.out.println(item);
            }
        }

        return "";
    }
}
