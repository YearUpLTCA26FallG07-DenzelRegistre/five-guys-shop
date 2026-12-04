package com.pluralsight;

import java.math.BigDecimal;

public class Meat extends Toppings {

    public Meat(String name, boolean extra) {
        super(name, extra);
    }
    @Override
    public BigDecimal getPrice(int breadSize){
        BigDecimal price = BigDecimal.valueOf(0);
        switch (breadSize){
            case 1: price = new BigDecimal("1.00"); if (isExtra()) price = price.add(new BigDecimal("0.50")); break;
            case 2: price = new BigDecimal("2.00"); if (isExtra()) price = price.add(new BigDecimal("1.00")); break;
            case 3: price = new BigDecimal("3.00"); if (isExtra()) price = price.add(new BigDecimal("1.50")); break;
        }
        return price;

    }
}
