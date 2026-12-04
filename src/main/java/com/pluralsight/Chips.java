package com.pluralsight;

import java.math.BigDecimal;

public class Chips extends Product {

    public Chips(String name) {
        super(name);
    }

    @Override
    public BigDecimal getPrice() {
        return new BigDecimal("1.50");
    }

    @Override
    public String getDescription() {
        return getName().trim();
    }
}

