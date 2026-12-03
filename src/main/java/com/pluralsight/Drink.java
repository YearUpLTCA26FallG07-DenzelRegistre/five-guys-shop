package com.pluralsight;

import java.math.BigDecimal;

public class Drink extends Product {
private String size;


    public Drink(String name, String size) {
        super(name);
        this.size = size;
    }

    @Override
    public BigDecimal getPrice() {
        return super.getPrice();
    }

    public String getName(){
        return name;
    }

    public String getSize(){
        return size;
    }
}
