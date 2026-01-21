package com.tnsif.onlineshopping.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.tnsif.onlineshopping.entities.*;
import com.tnsif.onlineshopping.features.ExtraFeatures;

public class CustomerService {

    private static Customer customer;
    private ProductService productService;
    private ExtraFeatures features; // extra features instance
    private static int orderIdCounter = 1;

    public CustomerService(ProductService productService, ExtraFeatures features) {
        this.productService = productService;
        this.features = features;
    }

    public void createCustomer(Scanner sc) {
        System.out.println("Enter your name: ");
        String name = sc.nextLine();
        System.out.println("Enter your email: ");
        String email = sc.nextLine();
        customer = new Customer(name, email);
        System.out.println("Customer created successfully!\n");
    }

    public void browseProducts() {
        System.out.println("=== Products Available ===");
        for (Product p : productService.getAllProducts()) {
            features.displayProduct(p.getName() + " - $" + p.getPrice());
        }
        System.out.println();
    }

    public void placeOrder(Scanner sc) {
        List<Product> cart = new ArrayList<>();
        while (true) {
            System.out.println("Enter product name to add to cart or 'done' to finish:");
            String input = sc.nextLine();
            if (input.equalsIgnoreCase("done")) break;

            Product product = productService.getProductByName(input);
            if (product != null) {
                cart.add(product);
                features.displayProduct(product.getName() + " added to cart!");
            } else {
                System.out.println("Product not found.");
            }
        }

        if (!cart.isEmpty()) {
            Order order = new Order(orderIdCounter++, customer, cart);
            features.displayProduct("Order placed successfully! Order ID: " + order.getOrderId());
        } else {
            System.out.println("Cart is empty. Order not placed.");
        }
    }
}
