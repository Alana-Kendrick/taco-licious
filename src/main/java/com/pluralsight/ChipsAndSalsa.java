package com.pluralsight;

import java.math.BigDecimal;

public class ChipsAndSalsa implements MenuItem {
    private String salsaType;

    public ChipsAndSalsa(String salsaType) {
        this.salsaType = salsaType;
    }

    public String getSalsaType() {
        return salsaType;
    }

    @Override
    public BigDecimal getPrice() {
        return new BigDecimal("1.50");
    }

    @Override
    public String toString() {
        return "ChipsAndSalsa{" +
                "salsaType='" + salsaType + '\'' +
                '}';
    }
}
