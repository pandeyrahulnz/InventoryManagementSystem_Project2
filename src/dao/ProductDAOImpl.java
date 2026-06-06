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
import database.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Product;

public class ProductDAOImpl implements ProductDAO {

    private Connection conn;

    public ProductDAOImpl() {
        conn = DBConnection.getConnection();
    }

@Override
public void addProduct(Product product) {

    String sql =
            "INSERT INTO Product VALUES (?, ?, ?, ?)";

    try {

        PreparedStatement ps =
                conn.prepareStatement(sql);

        ps.setInt(1, product.getProductId());
        ps.setString(2, product.getProductName());
        ps.setDouble(3, product.getProductPrice());
        ps.setInt(4, product.getStockQty());
        ps.executeUpdate();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

@Override
public List<Product> getAllProducts() {

    List<Product> products =
            new ArrayList<>();

    String sql =
            "SELECT * FROM Product";

    try {

        Statement stmt =
                conn.createStatement();

        ResultSet rs =
                stmt.executeQuery(sql);

        while (rs.next()) {

            Product product =
                    new Product(
                            rs.getInt("productId"),
                            rs.getString("productName"),
                            rs.getDouble("price"),
                            rs.getInt("quantity")
                    );

            products.add(product);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return products;
}

@Override
public Product searchProduct(int productId) {

    String sql =
            "SELECT * FROM Product WHERE productId = ?";

    try {

        PreparedStatement ps =
                conn.prepareStatement(sql);

        ps.setInt(1, productId);

        ResultSet rs =
                ps.executeQuery();

        if (rs.next()) {

            return new Product(
                    rs.getInt("productId"),
                    rs.getString("productName"),
                    rs.getDouble("price"),
                    rs.getInt("quantity")
            );
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return null;
}

    @Override
public void updateProduct(Product product) {

    String sql =
            "UPDATE Product "
            + "SET productName=?, price=?, quantity=? "
            + "WHERE productId=?";

    try {

        PreparedStatement ps =
                conn.prepareStatement(sql);

        ps.setString(1, product.getProductName());
        ps.setDouble(2, product.getPrice());
        ps.setInt(3, product.getQuantity());
        ps.setInt(4, product.getProductId());

        ps.executeUpdate();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
    @Override
public void deleteProduct(int productId) {

    String sql =
            "DELETE FROM Product WHERE productId=?";

    try {

        PreparedStatement ps =
                conn.prepareStatement(sql);

        ps.setInt(1, productId);

        ps.executeUpdate();

    } catch(SQLException e){
        e.printStackTrace();
    }
}
}