//Program to demonstrate Online Shopping Application
package com.tnsif.onlineshopping.application;

import java.util.Scanner;

import com.tnsif.onlineshopping.services.*;
import com.tnsif.onlineshopping.features.ExtraFeatures;

public class OnlineShopping {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Initialize Extra Features
        ExtraFeatures features = new ExtraFeatures();
        features.selectFeatures(); // user selects modes first

        // Initialize services
        ProductService productService = new ProductService(features);
        CustomerService customerService = new CustomerService(productService, features);
        AdminService adminService = new AdminService(productService, features);

        while (true) {
            System.out.println("\n=== ONLINE SHOPPING SYSTEM ===");
            System.out.println("1. Admin Menu");
            System.out.println("2. Customer Menu");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            String input = sc.nextLine().trim();
            switch (input) {
                case "1":
                    adminMenu(sc, adminService);
                    break;
                case "2":
                    customerMenu(sc, customerService);
                    break;
                case "3":
                case "Exit":
                case "exit":
                    System.out.println("Thank you for using Online Shopping System!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid input. Please enter 1-3.");
            }
        }
    }

    // Admin Menu
    private static void adminMenu(Scanner sc, AdminService adminService) {
        while (true) {
            System.out.println("\n=== ADMIN MENU ===");
            System.out.println("1. Add Product");
            System.out.println("2. Remove Product");
            System.out.println("3. Update Product");
            System.out.println("4. View Products");
            System.out.println("5. Back to Main Menu");
            System.out.print("Choose option: ");

            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1":
                    adminService.addProduct(sc);
                    break;
                case "2":
                    adminService.removeProduct(sc);
                    break;
                case "3":
                    adminService.updateProduct(sc);
                    break;
                case "4":
                    adminService.viewProducts();
                    break;
                case "5":
                    System.out.println("Returning to Main Menu...\n");
                    return;
                default:
                    System.out.println("Invalid choice. Enter 1-5.");
            }
        }
    }

    // Customer Menu
    private static void customerMenu(Scanner sc, CustomerService customerService) {
        while (true) {
            System.out.println("\n=== CUSTOMER MENU ===");
            System.out.println("1. Create Customer Profile");
            System.out.println("2. Browse Products");
            System.out.println("3. Place Order");
            System.out.println("4. Back to Main Menu");
            System.out.print("Choose option: ");

            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1":
                    customerService.createCustomer(sc);
                    break;
                case "2":
                    customerService.browseProducts();
                    break;
                case "3":
                    customerService.placeOrder(sc);
                    break;
                case "4":
                    System.out.println("Returning to Main Menu...\n");
                    return;
                default:
                    System.out.println("Invalid choice. Enter 1-4.");
            }
        }
    }
}
