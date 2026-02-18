import java.sql.*;

public class DBConnect {
    static final String URL = "jdbc:mysql://localhost:3306/food_connect";
    static final String USER = "root"; // change if needed
    static final String PASS = ""; // your MySQL password

    public static Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASS);
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL Driver not found!");
        } catch (SQLException e) {
            System.out.println(" Database connection error: " + e.getMessage());
        }
        return conn;
    }
}
