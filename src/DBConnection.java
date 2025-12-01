import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // ✅ Database credentials
    private static final String URL = "jdbc:mysql://localhost:3306/hospital";
    private static final String USER = "root";           // apna MySQL username
    private static final String PASS = "Nikita@12345";      // apna MySQL password

    // ✅ Load JDBC driver
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("✅ JDBC Driver loaded successfully!");
        } catch (ClassNotFoundException e) {
            System.out.println("❌ JDBC Driver load failed!");
            e.printStackTrace();
        }
    }

    // ✅ Method to get connection
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // ✅ Test connection
    public static void main(String[] args) {
        try (Connection con = DBConnection.getConnection()) {
            if (con != null && !con.isClosed()) {
                System.out.println("✅ Database connection SUCCESSFUL!");
            } else {
                System.out.println("❌ Database connection FAILED (connection is null/closed).");
            }
        } catch (SQLException e) {
            System.out.println("❌ Database connection FAILED!");
            System.out.println("Reason: " + e.getMessage());
        }
    }
}