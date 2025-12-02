package com.pluralsight;

import java.sql.*;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) throws SQLException {
        Scanner myScanner = new Scanner(System.in);
        try {
            System.out.print("Enter Username: ");
            String username = myScanner.nextLine();

            System.out.print("Enter password: ");
            String password = myScanner.nextLine();

            String url = "jdbc:mysql://localhost:3306/northwind";

            Connection connection = DriverManager.getConnection(url, username, password);

            boolean running = true;

            while (running) {
                System.out.println("\n ✨ What do you want to do? ✨");
                System.out.println("1. Display all products");
                System.out.println("2. Display all customers");
                System.out.println("3. Display Categories + Products");
                System.out.println("0. Exit");
                System.out.print("Enter choice please: ");

                String choice = myScanner.nextLine();

                switch (choice) {
                    case "1":
                        displayAllProducts(connection);
                        break;
                    case "2":
                        displayAllCustomers(connection);
                        break;
                    case "3":
                        displayAllCategories(connection);
                    case "0":
                        running = false;
                        System.out.println("See ya again!");
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }
            }

            connection.close();

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("Unknown error: " + e.getMessage());
        } finally {
            myScanner.close();
        }
    }

        private static void displayAllProducts(Connection connection){
            String query = "SELECT productID, productname, unitprice, unitsinstock FROM products";

            try (PreparedStatement preparedStatement = connection.prepareStatement(query);
                 ResultSet results = preparedStatement.executeQuery()) {

                System.out.printf("%-10s %-35s %-12s %-10s%n",
                        "ID", "Product Name", "Unit Price", "In Stock");
                System.out.println("---------------------------------------------------------------------");

                while (results.next()) {
                    int ID = results.getInt(1);
                    String name = results.getString(2);
                    double price = results.getDouble(3);
                    double stock = results.getDouble(4);

                    System.out.printf("%-10s %-35s %-12s %-10s%n",
                            ID, name, price, stock);
                }
            } catch (SQLException e) {
                System.out.println("Error loading products: " + e.getMessage());
                e.printStackTrace();
            }
        }
        private static void displayAllCustomers(Connection connection) {
            String query = "SELECT CompanyName, ContactName, Country, City, Phone FROM customers ORDER BY Country";

            try (PreparedStatement preparedStatement = connection.prepareStatement(query);
                 ResultSet results = preparedStatement.executeQuery()) {

                System.out.printf("%-25s %-35s %-20s %-15s %-20s%n",
                        "Company Name", "Contact Name", "Country", "City", "Phone");
                System.out.println("-----------------------------------------------------------------------------------------------------------");

                while (results.next()) {
                    String company = results.getString(1);
                    String contact = results.getString(2);
                    String country = results.getString(3);
                    String city = results.getString(4);
                    String phone = results.getString(5);

                    System.out.printf("%-25s %-35s %-20s %-15s %-20s%n",
                            company, contact, country, city, phone);
                }
            } catch (SQLException e) {
                System.out.println("Error loading products: " + e.getMessage());
                e.printStackTrace();
            }
        }
        private static void displayAllCategories(Connection connection) {
            String query;
        }
    }

//        PreparedStatement preparedStatement = connection.prepareStatement("SELECT productID, productname, unitprice, unitsinstock FROM products " +
//                                                                               "WHERE productname LIKE ?");
//
//        preparedStatement.setString(1, "%" + term + "%");
//
//        ResultSet results = preparedStatement.executeQuery();
//
//        System.out.printf("%-10s %-35s %-12s %-10s%n",
//                "ID", "Product Name", "Unit Price", "In Stock");
//        System.out.println("---------------------------------------------------------------------");
//
//        while (results.next()) {
//            int productID = results.getInt(1);
//            String name = results.getString(2);
//            double price = results.getDouble(3);
//            double stock = results.getDouble(4);
//
//            System.out.printf("%-10s %-35s %-12s %-10s%n",
//                    productID, name, price, stock);
//        }
