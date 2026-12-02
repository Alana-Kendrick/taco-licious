package com.pluralsight;

import java.math.BigDecimal;

public class PremiumTopping extends Topping {
    private boolean extra;

    public PremiumTopping(String name, boolean extra) {
        super(name);
        this.extra = extra;
    }

    public boolean isExtra() {
        return extra;
    }

    @Override
    public BigDecimal getPrice(String size) {
        return null;
    }
}
