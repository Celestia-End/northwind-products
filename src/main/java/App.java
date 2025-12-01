//import org.apache.logging.log4j.LogManager;
//import org.apache.logging.log4j.Logger;
import java.sql.*;

public class App {

//    private static final Logger logger = LogManager.getLogger(App.class);

    public static void main(String[] args) throws SQLException {

        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/northwind", "root", "yearup");) {
            String query = "SELECT ProductID, ProductName, UnitPrice, UnitsInStock FROM northwind.products;";

            PreparedStatement prepareStatement = connection.prepareStatement(query);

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
        } catch (SQLException e) {
            System.err.println("Houston, we have a problem" + e);
        }
        finally {
            System.out.println("Finally!!!");
        }

        System.out.println("------------------------------------------------------------------------");


    }
}