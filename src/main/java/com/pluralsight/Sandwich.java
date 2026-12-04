package com.pluralsight;

import java.math.BigDecimal;

public class Sandwich extends Product {
   String bread;
   int breadSize;
   private Meat meat;
   private Cheese cheese;
   private Sauces sauces;
   private RegularToppings regularToppings;

    public Sandwich(String bread, int breadSize) {
        super("Sandwich");
        this.bread = bread;
        this.breadSize = breadSize;
    }
    

    @Override
    public BigDecimal getPrice() {
        return super.getPrice();
    }
}
