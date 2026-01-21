package com.tnsif.onlineshopping.entities;

public class Product {

    private String name;
    private int price;

    // Constructor
    public Product(String name, int price) {
        this.name = name;
        this.price = price;
    }

    // Default constructor (optional)
    public Product() {
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    // Optional: nice toString for debugging
    @Override
    public String toString() {
        return name + " - $" + price;
    }

	public int getProductId() {
		// TODO Auto-generated method stub
		return 0;
	}
}
