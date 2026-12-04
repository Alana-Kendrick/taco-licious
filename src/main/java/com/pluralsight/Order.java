package com.pluralsight;

import com.pluralsight.menuitems.ChipsAndSalsa;
import com.pluralsight.menuitems.Drink;
import com.pluralsight.menuitems.MenuItem;
import com.pluralsight.menuitems.Taco;

import java.math.BigDecimal;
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

    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;

        for (MenuItem item : items) {
            total = total.add(item.getPrice());
        }

        return total;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public String receiptString() {
        for (MenuItem item : items) {
            return item.toString();
        }
        return "";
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
