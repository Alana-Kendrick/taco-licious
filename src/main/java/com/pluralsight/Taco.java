package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Taco implements MenuItem {
    private String shell;
    private String size;
    private List<Topping> toppings;
    private boolean covered;

    public Taco(String shell, String size, boolean covered) {
        this.shell = shell;
        this.size = size;
        this.covered = covered;
        toppings = new ArrayList<>();
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal total = BigDecimal.ZERO;

        if (size.equalsIgnoreCase("single")) {
            total = total.add(new BigDecimal("3.50"));
        } else if (size.equalsIgnoreCase("3-taco")) {
            total = total.add(new BigDecimal("9.00"));
        } else if (size.equalsIgnoreCase("burrito")) {
            total = total.add(new BigDecimal("8.50"));
        }

        for (Topping topping : toppings) {
            total = total.add(topping.getPrice(size));
        }

        return total;
    }

    @Override
    public String toString() {
        return "Taco{" +
                "shell='" + shell + '\'' +
                ", size='" + size + '\'' +
                ", toppings=" + toppings +
                ", covered=" + covered +
                '}';
    }
}
