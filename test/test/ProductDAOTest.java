/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package test;

/**
 *
 * @author pande
 */
import dao.ProductDAOImpl;
import org.junit.Test;
import static org.junit.Assert.*;
import model.Product;

public class ProductDAOTest {

    ProductDAOImpl dao = new ProductDAOImpl();

    @Test
    public void testDatabaseConnection() {

        assertNotNull(dao);

    }   
    @Test
public void testAddProduct() {

    Product p = new Product(100, "Test", 10, 5);

    dao.addProduct(p);

    Product result = dao.searchProduct(100);

    System.out.println(result);

    assertNotNull(result);
}

       @Test
public void testSearchProduct() {

    Product p =
        new Product(2000, "SearchTest", 10, 5);

    dao.addProduct(p);

    Product result =
        dao.searchProduct(2000);

    assertNotNull(result);

    assertEquals(
        "SearchTest",
        result.getProductName()
    );

}
    @Test
public void testUpdateProduct() {

    Product p =
        new Product(3000, "Old Product", 10, 5);

    dao.addProduct(p);

    Product updated =
        new Product(3000, "Updated Product", 20, 10);

    dao.updateProduct(updated);

    Product result =
        dao.searchProduct(3000);

    assertNotNull(result);

    assertEquals(
        "Updated Product",
        result.getProductName()
    );
}
    @Test
public void testDeleteProduct() {

    dao.deleteProduct(9999);

    Product result =
            dao.searchProduct(9999);

    assertNull(result);
}
}
