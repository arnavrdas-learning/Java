import java.sql.*;

public class DBoperations {
    public static void main(String[] args) {
        // Database credentials
        String url = "jdbc:mysql://localhost:3306/";
        String username = "root";
        String password = "ABCD@29";
        String dbName = "StudentDB";

        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        try {
            // Load the MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // 1. Connect to MySQL server
            conn = DriverManager.getConnection(url, username, password);
            stmt = conn.createStatement();
            System.out.println("1. Connected to MySQL server successfully");
            
            // ... rest of your original code ...
            
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found");
            e.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // Close resources
            try {
                if (rs != null)
                    rs.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
            try {
                if (stmt != null)
                    stmt.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
            try {
                if (conn != null)
                    conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}