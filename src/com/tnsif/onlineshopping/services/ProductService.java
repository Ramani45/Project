//Program to define Product Service - add, remove, retrieve products
package com.tnsif.onlineshopping.services;

import java.util.ArrayList;
import java.util.List;
import com.tnsif.onlineshopping.entities.Product;
import com.tnsif.onlineshopping.features.ExtraFeatures;

public class ProductService {

    private List<Product> products = new ArrayList<>();
    private ExtraFeatures features; // store extra features

    // Constructor that accepts ExtraFeatures
    public ProductService(ExtraFeatures features) {
        this.features = features;

        // Sample products
        products.add(new Product("Laptop", 50000));
        products.add(new Product("Smartphone", 20000));
        products.add(new Product("Headphones", 2000));
    }

    public List<Product> getAllProducts() {
        return products;
    }

    public Product getProductByName(String name) {
        for (Product p : products) {
            if (p.getName().equalsIgnoreCase(name)) return p;
        }
        return null;
    }

    public void displayAllProducts() {
        System.out.println("=== Product List ===");
        for (Product p : products) {
            features.displayProduct(p.getName() + " - $" + p.getPrice());
        }
        System.out.println();
    }

    // Add, remove, update methods for admin
    public void addProduct(Product p) {
        products.add(p);
        features.displayProduct(p.getName() + " added successfully!");
    }

    public boolean removeProduct(String name) {
        Product p = getProductByName(name);
        if (p != null) {
            products.remove(p);
            features.displayProduct(p.getName() + " removed successfully!");
            return true;
        }
        return false;
    }
}
