package model;

import java.util.*;

public class Product {
    private final String id;
    private String name;
    private double basePrice;

    public Product(String id, String name, double basePrice) {
        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
    }

    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public double getBasePrice() {
        return basePrice;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    public boolean equals(Object o) {
        if (!(o instanceof Product)) return false;
        return Objects.equals(id, ((Product) o).id);
    }
    public int hashCode() {
        return Objects.hash(id);
    }
    public String toString() {
        return "Product{id='%s', name='%s', basePrice=%.2f}".formatted(id, name, basePrice);
    }
}