package com.pluralsight;

public class Cheese extends Toppings{
    String name;
    Boolean extraCheese;

    public Cheese(String price, String type, Boolean extraCheese, String name) {
        super(price, type);
        this.extraCheese = extraCheese;
        this.name = name;
    }
}
