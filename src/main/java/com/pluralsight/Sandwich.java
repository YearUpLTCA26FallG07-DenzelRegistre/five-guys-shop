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

    public void addSauce(String sauce){
        sauces.add(new Sauces());
    }

    public void addTopping (String topping){
        regularToppings.add(topping);
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal price = BigDecimal.valueOf(0);

        switch (breadSize){
            case 1:
                price = BigDecimal.valueOf(5.50);
                break;
            case 2:
                price = BigDecimal.valueOf(7.00);
                break;
            case 3:
                price = BigDecimal.valueOf(8.50);
                break;
        }
        if (meat != null)   price += meat.getPrice(breadSize);
        if (cheese != null) price += cheese.getPrice(breadSize);
        price += regularToppings.getPrice();
        price += sauces.getPrice();

        return price;
    }

}
