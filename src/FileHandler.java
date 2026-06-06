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
import java.io.*;
import java.util.*;

public class FileHandler {

    private static final String FILE_NAME = "inventory_data.txt";

    // Save data to file
    public static void saveData(List<Product> products) {
        try (PrintWriter writer = new PrintWriter(FILE_NAME)) {

            for (Product p : products) {
                writer.println(p.toFileString());
            }

            System.out.println("✔ Data successfully stored.");
        } catch (Exception e) {
            System.out.println("⚠ Unable to save data.");
        }
    }

    // Load data from file
    public static List<Product> loadData() {
        List<Product> list = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;
            while ((line = reader.readLine()) != null) {
                list.add(Product.fromFileString(line));
            }

            System.out.println("✔ Previous data loaded.");
        } catch (Exception e) {
            System.out.println("ℹ No saved data found.");
        }

        return list;
    }
}