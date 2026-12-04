
package com.restaurant.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
        "jdbc:mysql://localhost:3306/restaurant_management";

    private static final String USER = "root";

    // Enter your updated MySQL password here
    private static final String PASSWORD = "Nandini@9515";

 


    public static Connection getConnection() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                URL, USER, PASSWORD
            );

            System.out.println("DATABASE CONNECTED SUCCESSFULLY!");

            return con;

        } catch (Exception e) {

            System.out.println("DATABASE CONNECTION FAILED!");
            e.printStackTrace();

            return null;
        }
    }
}