package com.litmus7.inventory_manager.dto;

public abstract class Product {
    private String id;
    private String name;
    private double price;
    private ProductStatus status;

    public Product(String id, String name, double price, ProductStatus status) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public ProductStatus getStatus() {
        return status;
    }

    public abstract String getProductType();
}
