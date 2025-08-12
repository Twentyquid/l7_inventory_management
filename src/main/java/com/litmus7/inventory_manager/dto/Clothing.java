package com.litmus7.inventory_manager.dto;

public class Clothing extends Product {
    private String size;
    private String material;

    public Clothing(String id, String name, double price, ProductStatus status, String size, String material) {
        super(id, name, price, status);
        this.size = size;
        this.material = material;
    }

    public String getSize() {
        return size;
    }

    public String getMaterial() {
        return material;
    }

    @Override
    public String getProductType() {
        return "Clothing";
    }
}
