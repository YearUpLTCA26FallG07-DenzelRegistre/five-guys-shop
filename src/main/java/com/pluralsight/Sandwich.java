package com.pluralsight;

import java.math.BigDecimal;

public class Sandwich extends Product {
   String bread;
   int breadSize;
   private Meat meat;
   private Cheese cheese;
   private Sauces sauces;

    public Sandwich(String name) {
        super(name);
    }

    @Override
    public BigDecimal getPrice() {
        return super.getPrice();
    }
}
