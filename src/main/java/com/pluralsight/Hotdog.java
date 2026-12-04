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
        BigDecimal price = new BigDecimal("4.00");


        if (meat.trim().equalsIgnoreCase("Beef")) {
            price = price.add(new BigDecimal("0.50"));
        }

        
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
    @Override
    public String getDescription() {
        StringBuilder sb = new StringBuilder(bread + " " + meat + " Hotdog");
        if (!regularToppings.isEmpty()) {
            sb.append("\n    Toppings: ");
            for (int i = 0; i < regularToppings.size(); i++) {
                if (i > 0) sb.append(", ");
                sb.append(regularToppings.get(i).getName());
            }
        }
        if (!sauces.isEmpty()) {
            sb.append("\n    Sauces: ");
            for (int i = 0; i < sauces.size(); i++) {
                if (i > 0) sb.append(", ");
                sb.append(sauces.get(i).getName());
            }
        }
        return sb.toString();
    }
}

