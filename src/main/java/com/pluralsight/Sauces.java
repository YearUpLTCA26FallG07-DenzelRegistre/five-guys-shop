package com.pluralsight;

import java.math.BigDecimal;

public class Sauces extends Toppings {

    public Sauces(String name) {
        super(name, false);
    }

    @Override
    public BigDecimal getPrice(int breadSize) {
        return BigDecimal.ZERO;
    }
}
