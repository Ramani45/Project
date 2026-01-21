package com.tnsif.onlineshopping.entities;

public class ProductQuantityPair {
    public Product product;
    public int quantity;

    public ProductQuantityPair(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }
}
