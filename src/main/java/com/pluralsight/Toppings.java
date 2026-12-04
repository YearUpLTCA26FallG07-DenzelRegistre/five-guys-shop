package com.pluralsight;

import java.math.BigDecimal;

public abstract class Toppings {
    private String name;
    private boolean extra;

    public Toppings(String name, boolean extra) {
        this.name = name;
        this.extra = extra;
    }

    public String getName() {
        return name;
    }

    public boolean isExtra() {
        return extra;
    }
    public abstract BigDecimal getPrice(int breadSize);
}
