// AdminService.java
package com.tnsif.onlineshopping.services;

import java.util.Scanner;
import com.tnsif.onlineshopping.entities.Product;
import com.tnsif.onlineshopping.features.ExtraFeatures;

public class AdminService {

    private ProductService productService;
    private ExtraFeatures features;

    // Constructor that accepts ProductService and ExtraFeatures
    public AdminService(ProductService productService, ExtraFeatures features) {
        this.productService = productService;
        this.features = features;
    }

    public void addProduct(Scanner sc) {
        System.out.print("Enter product name: ");
        String name = sc.nextLine();
        System.out.print("Enter product price: ");
        int price = Integer.parseInt(sc.nextLine());
        Product p = new Product(name, price);
        productService.addProduct(p);
    }

    public void removeProduct(Scanner sc) {
        System.out.print("Enter product name to remove: ");
        String name = sc.nextLine();
        if (!productService.removeProduct(name)) {
            System.out.println("Product not found.");
        }
    }

    public void updateProduct(Scanner sc) {
        System.out.print("Enter product name to update: ");
        String name = sc.nextLine();
        Product p = productService.getProductByName(name);
        if (p != null) {
            System.out.print("Enter new name: ");
            String newName = sc.nextLine();
            System.out.print("Enter new price: ");
            int newPrice = Integer.parseInt(sc.nextLine());
            p.setName(newName);
            p.setPrice(newPrice);
            features.displayProduct("Product updated successfully!");
        } else {
            System.out.println("Product not found.");
        }
    }

    public void viewProducts() {
        productService.displayAllProducts();
    }
}
