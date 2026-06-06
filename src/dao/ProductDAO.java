/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

/**
 *
 * @author pande
 */
import java.util.List;
import model.Product;

public interface ProductDAO {

    void addProduct(Product product);

    List<Product> getAllProducts();

    Product searchProduct(int productId);

    void updateProduct(Product product);

    void deleteProduct(int productId);
}