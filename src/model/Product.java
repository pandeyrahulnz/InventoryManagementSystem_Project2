package model;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author pande
 */
public class Product {

    // Product attributes
    private int productId;
    private String productName;
    private double productPrice;
    private int stockQty;

    public Product(int productId, String productName, double productPrice, int stockQty) {
        this.productId = productId;
        this.productName = productName;
        this.productPrice = productPrice;
        this.stockQty = stockQty;
    }

    public int getProductId() { return productId; }
    public String getProductName() { return productName; }
    public double getProductPrice() { return productPrice; }
    public int getStockQty() { return stockQty; }

    public void setProductName(String productName) { this.productName = productName; }
    public void setProductPrice(double productPrice) { this.productPrice = productPrice; }
    public void setStockQty(int stockQty) { this.stockQty = stockQty; }

    // Convert object to file format
    public String toFileString() {
        return productId + "," + productName + "," + productPrice + "," + stockQty;
    }

    // Convert file data back to object
    public static Product fromFileString(String line) {
        String[] parts = line.split(",");
        return new Product(
            Integer.parseInt(parts[0]),
            parts[1],
            Double.parseDouble(parts[2]),
            Integer.parseInt(parts[3])
        );
    }

    @Override
    public String toString() {
        return "[ID: " + productId + "] " + productName + 
               " | Price: $" + productPrice + 
               " | Stock: " + stockQty;
    }

    public double getPrice() {
    return productPrice;
}

public int getQuantity() {
    return stockQty;
}
}
