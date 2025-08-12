package com.litmus7.inventory_manager.dto;

public class Electronics extends Product {
    private String brand;
    private String warrantyMonths;

    public Electronics(String id, String name, double price, ProductStatus status, String brand,
            String warrantyMonths) {
        super(id, name, price, status);
        this.brand = brand;
        this.warrantyMonths = warrantyMonths;
    }

    public String getBrand() {
        return brand;
    }

    public String getWarrantyMonths() {
        return warrantyMonths;
    }

    @Override
    public String getProductType() {
        return "Electronics";
    }
}
