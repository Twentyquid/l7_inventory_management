package com.litmus7.inventory_manager.dto;

public enum ProductStatus {
    AVAILABLE,
    OUT_OF_STOCK,
    DISCONTINUED;

    @Override
    public String toString() {
        return name().toLowerCase().replace('_', ' ');
    }
}
