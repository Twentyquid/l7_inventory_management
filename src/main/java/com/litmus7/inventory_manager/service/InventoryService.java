package com.litmus7.inventory_manager.service;

import java.util.Comparator;
import java.util.List;

import com.litmus7.inventory_manager.dao.InventoryDao;
import com.litmus7.inventory_manager.dto.Product;
import com.litmus7.inventory_manager.exception.ProductDaoException;
import com.litmus7.inventory_manager.exception.ProductServiceException;

public class InventoryService {
    public static boolean addProduct(Product product) throws ProductServiceException {
        try {
            InventoryDao.addProduct(product);
            return true;
        } catch (ProductDaoException e) {
            throw new ProductServiceException("Failed to add product", e);
        }
    }

    public static List<Product> getAllProducts() throws ProductServiceException {
        try {
            return InventoryDao.getAllProducts();
        } catch (ProductDaoException e) {
            throw new ProductServiceException("Failed to get all products", e);
        }
    }

    public static List<Product> getProductsByCategory(String category) throws ProductServiceException {
        try {
            return InventoryDao.getProductsByCategory(category);
        } catch (ProductDaoException e) {
            throw new ProductServiceException("Failed to get products by category", e);
        }
    }

    public static List<Product> sortProducts(Comparator<Product> comparator) throws ProductServiceException {
        try {
            List<Product> products = InventoryDao.getAllProducts();
            products.sort(comparator);
            return products;
        } catch (ProductDaoException e) {
            throw new ProductServiceException("Failed to sort products", e);
        }
    }
}