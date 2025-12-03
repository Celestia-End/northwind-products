import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws SQLException{

        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        dataSource.setUsername("root");
        dataSource.setPassword("yearup");

        Connection connection = dataSource.getConnection();

        System.out.println();

        boolean running = true;

        Scanner scanner = new Scanner(System.in);

        while (running) {

            System.out.println("Hello, Welcome to Northwind Traders. How can we help you?\n" +
                    "1) Display all products\n" +
                    "2) Display all customers\n" +
                    "3) Display both products and customers\n" +
                    "4) Exit\n" +
                    "Select an option from above\n");

            String userResponse = scanner.nextLine();

            switch (userResponse) {
                case "1":
                    queryProducts(dataSource);
                    break;
                case "2":
                    queryCustomers(dataSource);
                    break;
                case "3":
                    queryCustomers(dataSource);
                    System.out.println();
                    queryProducts(dataSource);
                    break;
                case "4":
                    running = false;
                    System.out.println("Goodbye");
                    break;
                default:
                    System.out.println("Uhh what? Try again.");
            }
        }
    }

    public static void queryProducts(BasicDataSource dataSource) {

        String query = "SELECT ProductID, ProductName, UnitPrice, UnitsInStock FROM northwind.products;";

        try (Connection connection = dataSource.getConnection();) {
                //(Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/northwind", "root", "yearup");) {

            PreparedStatement prepareStatement = connection.prepareStatement(query);
            ResultSet resultSet = prepareStatement.executeQuery();

            System.out.println();

            System.out.printf("%-10s %-35s %-10s %-10s%n", "ProductId", "ProductName", "UnitPrice", "UnitsInStock");

            System.out.println("------------------------------------------------------------------------------------");

            while (resultSet.next()) {
                int productId = resultSet.getInt("ProductId");
                String productName = resultSet.getString("ProductName");
                double unitPrice = resultSet.getDouble("UnitPrice");
                int unitsInStock = resultSet.getInt("UnitsInStock");
                System.out.printf("%-10d %-35s %-10.2f %-10d%n", productId, productName, unitPrice, unitsInStock);
            }
        } catch (SQLException e) {
            System.err.println("Houston, we have a problem" + e);
        }
        System.out.println("-------------------------------------------------------------------------------------------------------------------");
    }

    public static void queryCustomers(BasicDataSource dataSource) {

        String query = "SELECT ContactName, CompanyName, City, Country, Phone FROM northwind.customers;";

        try (Connection connection = dataSource.getConnection();) {
                //(Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/northwind", "root", "yearup");) {

            PreparedStatement prepareStatement = connection.prepareStatement(query);

            ResultSet resultSet = prepareStatement.executeQuery();

            System.out.println();

            System.out.printf("%-25s %-30s %-20s %-15s %-15s%n", "ContactName", "CompanyName", "City", "Country", "Phone");

            System.out.println("-------------------------------------------------------------------------------------------------------");

            while (resultSet.next()) {
                String contactName = resultSet.getString("ContactName");
                String companyName = resultSet.getString("CompanyName");
                String city = resultSet.getString("City");
                String country = resultSet.getString("Country");
                String phone = resultSet.getString("Phone");


                System.out.printf("%-25s %-30s %-20s %-15s %-15s%n", contactName, companyName, city, country, phone);
            }
        } catch (SQLException e) {
            System.err.println("Houston, we have a problem" + e);
        }
        System.out.println("------------------------------------------------------------------------");
    }
}