// Program to define Customer entity
package com.tnsif.onlineshopping.entities;

public class Customer {

    private String name;
    private String email;

    // Constructor with parameters
    public Customer(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // Default constructor (optional)
    public Customer() {
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Optional: for debugging
    @Override
    public String toString() {
        return "Customer [name=" + name + ", email=" + email + "]";
    }
}
