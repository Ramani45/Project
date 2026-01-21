package com.tnsif.onlineshopping.entities;

import java.util.List;

public class Order {
    private int orderId;
    private Customer customer;
    private List<Product> products;
    private String status;

    public Order(int orderId, Customer customer, List<Product> cart) {
        this.orderId = orderId;
        this.customer = customer;
        this.products = cart;
        this.status = "Pending";
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String toString() {
        return "Order ID: " + orderId + " | Status: " + status;
    }

	public String getOrderId() {
		// TODO Auto-generated method stub
		return null;
	}
}
