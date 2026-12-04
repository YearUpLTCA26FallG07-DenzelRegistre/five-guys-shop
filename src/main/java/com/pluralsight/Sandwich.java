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
    public void setMeat(Meat meat){
        this.meat = meat;
    }
    public void setCheese(Cheese cheese){
        this.cheese = cheese;
    }

    public void addSauce(String sauce){
        sauce.add(sauce);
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
