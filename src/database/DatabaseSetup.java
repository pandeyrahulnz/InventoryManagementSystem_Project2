/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package database;

/**
 *
 * @author pande
 */

import java.sql.Connection;
import java.sql.Statement;

public class DatabaseSetup {

    public static void createTable() {

        try {

            Connection conn =
                    DBConnection.getConnection();

            Statement stmt =
                    conn.createStatement();

            stmt.executeUpdate(
                    "CREATE TABLE Product ("
                    + "productId INT PRIMARY KEY, "
                    + "productName VARCHAR(100), "
                    + "price DOUBLE, "
                    + "quantity INT)"
            );

            System.out.println("Product table created.");

        } catch (Exception e) {

            System.out.println("Product table already exists.");
        }
    }
}