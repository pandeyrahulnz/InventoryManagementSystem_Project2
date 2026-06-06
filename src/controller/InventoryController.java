/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

/**
 *
 * @author pande
 */

import dao.ProductDAO;
import dao.ProductDAOImpl;
import model.Product;
import java.util.List;

public class InventoryController {

    private ProductDAO dao;

    public InventoryController() {
        dao = new ProductDAOImpl();
    }

    public boolean productExists(int id){

    return dao.searchProduct(id) != null;
}
    
    public void addProduct(Product product) {
        dao.addProduct(product);
    }

    public List<Product> getAllProducts() {
        return dao.getAllProducts();
    }

    public Product searchProduct(int id) {
        return dao.searchProduct(id);
    }

    public void updateProduct(Product product) {
        dao.updateProduct(product);
    }

    public void deleteProduct(int id) {
        dao.deleteProduct(id);
    }

  //  public boolean productExists(int id) {
      
}