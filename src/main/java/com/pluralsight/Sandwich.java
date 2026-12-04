package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Sandwich extends Product {
   private String bread;
   private int breadSize;
   private Meat meat;
   private Cheese cheese;
   private ArrayList<Sauces> sauces = new ArrayList<>();
   private ArrayList<RegularToppings> regularToppings = new ArrayList<>();


    public Sandwich(String bread, int breadSize) {
        super("Sandwich");
        this.bread = bread;
        this.breadSize = breadSize;
    }
    public void setMeat(Meat meat){
        this.meat = meat;
    }
    public void setCheese(Cheese cheese){
        this.cheese = cheese;
    }

    public void addSauce(String name){
        sauces.add(new Sauces(name));
    }

    public void addTopping (String name){
        regularToppings.add(new RegularToppings(name));
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal price = BigDecimal.valueOf(0);

        switch (breadSize){
            case 1:
                price = new  BigDecimal("5.50");
                break;
            case 2:
                price = new  BigDecimal("7.00");
                break;
            case 3:
                price = new  BigDecimal("8.50");
                break;
        }
        if (meat != null)   price = price.add(meat.getPrice(breadSize));
        if (cheese != null) price = price.add(cheese.getPrice(breadSize));

       for (RegularToppings t : regularToppings){
           price = price.add(t.getPrice(breadSize));
       }
       for (Sauces s : sauces){
           price = price.add(s.getPrice(breadSize));
       }

        return price;
    }

}
