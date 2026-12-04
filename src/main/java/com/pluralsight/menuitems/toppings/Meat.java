package com.pluralsight.menuitems.toppings;

import java.math.BigDecimal;

public class Meat extends PremiumTopping {
    public Meat(String name, boolean extra, String size) {
        super(name, extra);
    }

    @Override
    public BigDecimal getPrice(String size) {
        if (isExtra()) {
            if (size.equalsIgnoreCase("single")) {
                return new BigDecimal("1.50");
            } else if (size.equalsIgnoreCase("3-taco")) {
                return new BigDecimal("3.00");
            } else if (size.equalsIgnoreCase("burrito")) {
                return new BigDecimal("4.50");
            } else {
                return null;
            }
        } else {
            if (size.equalsIgnoreCase("single")) {
                return new BigDecimal("1.00");
            } else if (size.equalsIgnoreCase("3-taco")) {
                return new BigDecimal("2.00");
            } else if (size.equalsIgnoreCase("burrito")) {
                return new BigDecimal("3.00");
            } else {
                return null;
            }
        }
    }
}
