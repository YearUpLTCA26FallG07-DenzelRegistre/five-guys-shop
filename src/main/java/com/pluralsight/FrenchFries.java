package com.pluralsight;

public class FrenchFries extends Product {
private String size;


    public FrenchFries(String name, String size) {
        super(name);
        this.size = size;
    }

    public String getName(){
        return name;
    }

    public String getSize(){
        return size;
    }

}
