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
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static Connection connection;

    private DBConnection() {
    }

    public static Connection getConnection() {

        try {

            if (connection == null || connection.isClosed()) {

                String url =
                        "jdbc:derby:InventoryDB;create=true";

                connection =
                        DriverManager.getConnection(url);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return connection;
    }
}