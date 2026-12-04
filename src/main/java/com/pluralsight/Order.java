package com.pluralsight;


import java.math.BigDecimal;
import java.util.ArrayList;

public class Order {
    private ArrayList<Product> products = new ArrayList<>();

    public void add(Product product) {
        products.add(product);
    }
    public boolean isEmpty() {
        return products.isEmpty();
    }
    public void clear() {
        products.clear();
    }

    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (Product p : products) {
            total = total.add(p.getPrice());
        }
        return total;
    }

    public ArrayList<Product> getProducts() {
        return products;
    }
}
