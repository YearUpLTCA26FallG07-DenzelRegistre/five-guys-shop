package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Hotdog extends Product{
    private String bread;
    private String meat;
    private ArrayList<RegularToppings> regularToppings = new ArrayList<>();
    private ArrayList<Sauces> sauces = new ArrayList<>();

    public Hotdog(String bread, String meat) {
        super("Hotdog");
        this.bread = bread;
        this.meat = meat;
    }

    public void addTopping(String name) {
        regularToppings.add(new RegularToppings(name));
    }

    public void addSauce(String name){
        sauces.add(new Sauces(name));
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal price = new BigDecimal("4.00");   // base price (placeholder)

        // beef costs a bit more than chicken (placeholder, remove if not needed)
        if (meat.trim().equalsIgnoreCase("Beef")) {
            price = price.add(new BigDecimal("0.50"));
        }

        // regular toppings are free, but this keeps it correct if that changes
        for (RegularToppings t : regularToppings) {
            price = price.add(t.getPrice(1));
        }
        for (Sauces s : sauces) {                            // new
            price = price.add(s.getPrice(1));
        }

        return price;
    }
    @Override
    public String toString() {
        return bread.trim() + " " + meat.trim() + " hotdog, toppings: " + regularToppings.size()
                + ", sauces: " + sauces.size()
                + String.format(", $%.2f", getPrice());
    }
}

