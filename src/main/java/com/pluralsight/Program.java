package com.pluralsight;

import java.sql.*;

public class Program {
    public static void main(String[] args) throws SQLException {
        String url = "jdbc:mysql://localhost:3306/northwind";
        String username = args[0];
        String password = args[1];


        Connection connection;
        connection = DriverManager.getConnection(url, username, password);

        Statement statement = connection.createStatement();

        String query = " SELECT productname FROM products";

        ResultSet results = statement.executeQuery(query);

        while (results.next()) {
            String products = results.getString("productname");
            System.out.println(products);
        }
        connection.close();
    }
}
