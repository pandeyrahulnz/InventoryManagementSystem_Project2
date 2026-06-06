/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author pande
 */

import dao.ProductDAOImpl;
import model.Product;
import java.util.List;
import dao.DAOFactory;
import dao.ProductDAO;

public class Main {

    public static void main(String[] args) {

       ProductDAO dao =
        DAOFactory.getProductDAO();

        List<Product> products = dao.getAllProducts();

        for (Product p : products) {

            System.out.println(
                    p.getProductId() + " | "
                    + p.getProductName() + " | "
                    + p.getPrice() + " | "
                    + p.getQuantity()
            );
        }
    }
}