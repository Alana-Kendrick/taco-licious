package com.pluralsight.menuitems;

import java.math.BigDecimal;

public class Drink implements MenuItem {
    private String flavor;
    private String size;

    public Drink(String flavor, String size) {
        this.flavor = flavor;
        this.size = size;
    }

    public String getFlavor() {
        return flavor;
    }

    public String getSize() {
        return size;
    }

    @Override
    public BigDecimal getPrice() {
        if (size.equalsIgnoreCase("small")) {
            return new BigDecimal("2.00");
        } else if (size.equalsIgnoreCase("medium")) {
            return new BigDecimal("2.50");
        } else if (size.equalsIgnoreCase("large")) {
            return new BigDecimal("3.00");
        } else {
            return null;
        }
    }

    @Override
    public String toString() {
        return String.format("Flavor:%15s | Size:%15s%n", flavor, size);
    }
}
