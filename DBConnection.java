package umt.stepin.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DBConnection {
    private static final String URL = System.getenv().getOrDefault(
        "STEPIN_DB_URL",
        "jdbc:mysql://localhost:3306/stepin_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Kuala_Lumpur"
    );
    private static final String USER = System.getenv().getOrDefault("STEPIN_DB_USER", "root");
    private static final String PASSWORD = System.getenv().getOrDefault("STEPIN_DB_PASSWORD", "admin");

    private DBConnection() {}

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            throw new SQLException("MySQL JDBC Driver was not found. Check the Maven dependency.", ex);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
