package com.pluralsight;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<MenuItem> items;

    public Order() {
        items = new ArrayList<MenuItem>();
    }

    public void addItem(MenuItem item) {
        items.add(item);
    }

    @Override
    public String toString() {
        System.out.println("Drinks");
        System.out.println("========================");
        for (MenuItem item : items) {
            if (item instanceof Drink) {
                return(item.toString());
            }
        }


        return "";
    }
}
