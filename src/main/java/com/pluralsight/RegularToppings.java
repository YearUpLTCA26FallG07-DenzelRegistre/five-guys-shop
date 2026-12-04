package com.pluralsight;

import java.math.BigDecimal;

public class RegularToppings extends Toppings {

    public RegularToppings(String name) {
        super(name, false);
    }

    @Override
    public BigDecimal getPrice(int breadSize) {
        return BigDecimal.ZERO;
    }
}
