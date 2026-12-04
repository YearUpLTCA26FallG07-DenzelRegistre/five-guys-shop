package com.pluralsight;

import java.math.BigDecimal;

public class Cheese extends Toppings{

    public Cheese(String name, boolean extra) {
        super(name, extra);
    }
    @Override
    public BigDecimal getPrice(int breadSize) {
        BigDecimal price = BigDecimal.ZERO;
        switch (breadSize) {
            case 1: price = new BigDecimal("0.75"); if (isExtra()) price = price.add(new BigDecimal("0.30")); break;
            case 2: price = new BigDecimal("1.50"); if (isExtra()) price = price.add(new BigDecimal("0.60")); break;
            case 3: price = new BigDecimal("2.25"); if (isExtra()) price = price.add(new BigDecimal("0.90")); break;
        }
        return price;
    }
}
