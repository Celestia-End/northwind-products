import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.*;

public class App {

    private static final Logger logger = LogManager.getLogger(App.class);

    public static void main(String[] args) throws SQLException {
        Connection connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/northwind", "root", "yearup");

        System.out.println("Connected to: " + connection.getCatalog());

        String query = "SELECT ProductName from northwind.products";
        PreparedStatement prepareStatement = connection.prepareStatement(query);
        ResultSet results = prepareStatement.executeQuery();

        while (results.next()) {
            String productName;
            productName = results.getString("ProductName");
            System.out.println(productName);
        }


        connection.close();
    }
}

