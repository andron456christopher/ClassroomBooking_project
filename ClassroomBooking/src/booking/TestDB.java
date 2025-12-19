
package booking;

import java.sql.Connection;
import java.sql.SQLException;

public class TestDB {
    public static void main(String[] args) {
        System.out.println("Starting MySQL connection test...");
        try (Connection conn = DBConnection.getConnection()) {
            if (conn != null) {
                System.out.println("Connected to successfully!");
            } else {
                System.out.println("Connection object is null.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}