package com.pluralsight;

import java.math.BigDecimal;

public class Drink extends Product {
private String size;


    public Drink(String name, String size) {
        super(name);
        this.size = size;
    }

    public String getSize() {
        return size;
    }
    public String getName(){
        return name;

    }
    @Override
    public String getDescription() {
        return size + " " + getName();
    }

    @Override
    public BigDecimal getPrice() {
        switch (size) {
            case "Small":  return new BigDecimal("2.00");
            case "Medium": return new BigDecimal("2.50");
            case "Large":  return new BigDecimal("3.00");
            default:       return BigDecimal.ZERO;
        }
    }

}
