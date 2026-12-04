package com.pluralsight;

import java.math.BigDecimal;

public class FrenchFries extends Product {
private String size;


    public FrenchFries(String name, String size) {
        super(name);
        this.size = size;
    }

    public String getSize() {
        return size;
    }

    @Override
    public BigDecimal getPrice() {
        switch (size.trim()) {
            case "Small":  return new BigDecimal("2.00");
            case "Medium": return new BigDecimal("2.50");
            case "Large":  return new BigDecimal("3.00");
            default:       return BigDecimal.ZERO;
        }
    }

    @Override
    public String getDescription() {
        return getSize().trim() + " " + getName().trim();
    }
}
