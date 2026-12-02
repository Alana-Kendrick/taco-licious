package com.pluralsight;

import java.math.BigDecimal;

public class Cheese extends PremiumTopping {
    private String size;

    public Cheese(String name, boolean extra, String size) {
        super(name, extra);
        this.size = size;
    }

    @Override
    public BigDecimal getPrice(String size) {
        if (!isExtra()) {
            if (size.equalsIgnoreCase("single")) {
                return new BigDecimal("0.75");
            } else if (size.equalsIgnoreCase("3-taco")) {
                return new BigDecimal("1.50");
            } else if (size.equalsIgnoreCase("burrito")) {
                return new BigDecimal("2.25");
            } else {
                return null;
            }
        } else {
            if (size.equalsIgnoreCase("single")) {
                return new BigDecimal("1.05");
            } else if (size.equalsIgnoreCase("3-taco")) {
                return new BigDecimal("2.10");
            } else if (size.equalsIgnoreCase("burrito")) {
                return new BigDecimal("3.15");
            } else {
                return null;
            }
        }
    }
}
