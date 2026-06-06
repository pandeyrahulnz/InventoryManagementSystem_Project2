package controller;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author pande
 */
import model.Product;
import java.util.*;

public class InventoryService {

    // Stores all products
    private List<Product> productList = new ArrayList<>();

    // Add product to list
    public void addProduct(Product product) {
        productList.add(product);
    }

    // Display all products
    public void displayAllProducts() {
        if (productList.isEmpty()) {
            System.out.println("No items found in inventory.");
            return;
        }

        for (Product item : productList) {
            System.out.println(item);
        }
    }

    // Find product by ID
    public Product findProduct(int id) {
        for (Product item : productList) {
            if (item.getProductId() == id) return item;
        }
        return null;
    }

    // Update product details
    public boolean modifyProduct(int id, String name, double price, int qty) {
        Product item = findProduct(id);
        if (item != null) {
            item.setProductName(name);
            item.setProductPrice(price);
            item.setStockQty(qty);
            return true;
        }
        return false;
    }

    // Remove product
    public boolean removeProduct(int id) {
        return productList.removeIf(p -> p.getProductId() == id);
    }

    public List<Product> getProductList() {
        return productList;
    }
}