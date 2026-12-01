package com.pluralsight;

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
            return BigDecimal.valueOf(2.00);
        } else if (size.equalsIgnoreCase("medium")) {
            return BigDecimal.valueOf(2.50);
        } else if (size.equalsIgnoreCase("large")) {
            return BigDecimal.valueOf(3.00);
        } else {
            return null;
        }
    }

    @Override
    public String toString() {
        return String.format("Flavor:%15s | Size:%15s", flavor, size);
    }
}
