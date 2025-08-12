package com.litmus7.inventory_manager.controller;

import com.litmus7.inventory_manager.dto.Product;
import com.litmus7.inventory_manager.dto.Response;
import com.litmus7.inventory_manager.exception.ProductServiceException;
import com.litmus7.inventory_manager.service.InventoryService;
import java.util.List;
import java.util.Comparator;

public class InventoryController {
    public static Response<Boolean> saveProduct(Product product) {
        try {
            boolean isSuccess = InventoryService.addProduct(product);
            if (isSuccess) {
                return Response.success(true);
            } else {
                return Response.failure("Failed to add product");
            }
        } catch (ProductServiceException e) {
            return Response.failure("Failed to add product");
        }
    }

    public static Response<List<Product>> getAllProducts() {
        try {
            List<Product> products = InventoryService.getAllProducts();
            return Response.success(products);
        } catch (ProductServiceException e) {
            return Response.failure("Failed to retrieve products");
        }
    }

    public static Response<List<Product>> getProductsByCategory(String category) {
        try {
            List<Product> products = InventoryService.getProductsByCategory(category);
            return Response.success(products);
        } catch (ProductServiceException e) {
            return Response.failure("Failed to retrieve products by category");
        }
    }

    public static Response<List<Product>> sortProducts(Comparator<Product> comparator) {
        try {
            List<Product> products = InventoryService.sortProducts(comparator);
            return Response.success(products);
        } catch (ProductServiceException e) {
            return Response.failure("Failed to sort products");
        }
    }
}
