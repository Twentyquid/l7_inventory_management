package com.litmus7.inventory_manager.dao;

import com.litmus7.inventory_manager.dto.Product;
import com.litmus7.inventory_manager.exception.ProductDaoException;
import java.util.ArrayList;
import java.util.List;

public class InventoryDao {
    public static boolean addProduct(Product product) throws ProductDaoException {
        try {
            // Code to add product to the database
            return true;
        } catch (Exception e) {
            throw new ProductDaoException("Failed to add product", e);
        }
    }

    public static List<Product> getAllProducts() throws ProductDaoException {
        try {
            // Code to get all products from the database
            return new ArrayList<>();
        } catch (Exception e) {
            throw new ProductDaoException("Failed to get all products", e);
        }
    }

    public static List<Product> getProductsByCategory(String category) throws ProductDaoException {
        try {
            // Code to get products by category from the database
            return new ArrayList<>();
        } catch (Exception e) {
            throw new ProductDaoException("Failed to get products by category", e);
        }
    }
}
