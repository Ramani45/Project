// Program to define Order Service - place the order, update the status, retrieve order by ID and List all orders
// Program to define Order Service - place the order, update the status, retrieve order by ID and List all orders
package com.tnsif.onlineshopping.services;

import java.util.Scanner;

public class OrderService {

    private ProductService productService;

    public OrderService(ProductService productService) {
        this.productService = productService;
    }

    public void updateOrderStatus(Scanner sc) {
        System.out.println("Order status updated (Demo)");
    }

    public void viewAllOrders() {
        System.out.println("Orders viewed (Demo)");
    }
}
