package com.pluralsight;

import java.math.BigDecimal;

public abstract class Product {
    protected String name;

    public Product(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }

    public BigDecimal getPrice(){
        return null;
    }
    public String getDescription() {
        return getName();
    }


}

