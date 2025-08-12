package com.litmus7.inventory_manager.ui;

import java.util.List;

import com.litmus7.inventory_manager.controller.InventoryController;
import com.litmus7.inventory_manager.dto.Product;
import com.litmus7.inventory_manager.dto.Response;

public class Main {
    public static void main(String[] args) {

        Response<Boolean> addProductResponse = InventoryController.saveProduct(null);

        Response<List<Product>> viewAllResponse = InventoryController.getAllProducts();

        Response<List<Product>> productCategoryResponse = InventoryController.getProductsByCategory("categoryName");

        Response<List<Product>> sortProductResponse = InventoryController.sortProducts(null); // pass comparator

    }
}