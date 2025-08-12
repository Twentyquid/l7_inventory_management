package com.litmus7.inventory_manager.dto;

public class Grocery extends Product {
    private String expiryDate;
    private double weightKg;

    public Grocery(String id, String name, double price, ProductStatus status, String expiryDate, double weightKg) {
        super(id, name, price, status);
        this.expiryDate = expiryDate;
        this.weightKg = weightKg;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public double getWeightKg() {
        return weightKg;
    }

    @Override
    public String getProductType() {
        return "Grocery";
    }
}
