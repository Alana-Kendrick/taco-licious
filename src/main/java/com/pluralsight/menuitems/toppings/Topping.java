package com.pluralsight.menuitems.toppings;

import java.math.BigDecimal;

public abstract class Topping {
    private String name;

    public Topping(String name) {
        this.name = name;
    }

    public abstract BigDecimal getPrice(String size);

    @Override
    public String toString() {
        return name;
    }
}
