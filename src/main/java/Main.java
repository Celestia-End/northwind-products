import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        dataSource.setUsername("root");
        dataSource.setPassword("yearup");

        System.out.println("Hello, Welcome to Northwind Traders. How can we help you?\n" +
                "1) Display all products\n" +
                "2) Display all customers\n" +
                "3) Display both products and customers\n" +
                "4) Exit\n" +
                "Select an option from above\n");

        Scanner scanner = new Scanner(System.in);
        String userResponse = scanner.nextLine();
        switch (userResponse) {
            case "1": queryProducts(dataSource);
            break;
            case "2": queryCustomers(dataSource);
            break;
            default:
                System.out.println("Uhh what?");
        }
    }

    public static void queryProducts(BasicDataSource dataSource) {
        try (Connection connection = dataSource.getConnection();) {
                //(Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/northwind", "root", "yearup");) {

            String query = "SELECT ProductID, ProductName, UnitPrice, UnitsInStock FROM northwind.products;";

            PreparedStatement prepareStatement = connection.prepareStatement(query);
            prepareStatement.close();
            ResultSet resultSet = prepareStatement.executeQuery();

            System.out.println();

            System.out.printf("%-10s %-35s %-10s %-10s%n", "ProductId", "ProductName", "UnitPrice", "UnitsInStock");

            System.out.println("------------------------------------------------------------------------");

            while (resultSet.next()) {
                int productId = resultSet.getInt("ProductId");
                String productName = resultSet.getString("ProductName");
                double unitPrice = resultSet.getDouble("UnitPrice");
                int unitsInStock = resultSet.getInt("UnitsInStock");
                System.out.printf("%-10d %-35s %-10.2f %-10d%n", productId, productName, unitPrice, unitsInStock);
            }
            connection.close();
        } catch (SQLException e) {
            System.err.println("Houston, we have a problem" + e);
        }
        System.out.println("------------------------------------------------------------------------");
    }

    public static void queryCustomers(BasicDataSource dataSource) {
        try (Connection connection = dataSource.getConnection();) {
                //(Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/northwind", "root", "yearup");) {


            String query = "SELECT ContactName, CompanyName, City, Country, Phone FROM northwind.customers;";

            PreparedStatement prepareStatement = connection.prepareStatement(query);

            ResultSet resultSet = prepareStatement.executeQuery();

            System.out.println();

            System.out.printf("%-10s %-35s %-10s %-10s%n", "ContactName", "CompanyName", "City", "Country", "Phone");

            System.out.println("------------------------------------------------------------------------");

            while (resultSet.next()) {
                String contactName = resultSet.getString("ContactName");
                String companyName = resultSet.getString("CompanyName");
                String city = resultSet.getString("City");
                String country = resultSet.getString("Country");
                int phone = resultSet.getInt("Phone");


                System.out.printf("%-10d %-35s %-10.2f %-10d%n", contactName, companyName, city, country, phone);
            }
            connection.close();
        } catch (SQLException e) {
            System.err.println("Houston, we have a problem" + e);
        }
        System.out.println("------------------------------------------------------------------------");
    }
}