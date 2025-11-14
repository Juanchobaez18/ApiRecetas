package sena.adso.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = System.getenv().getOrDefault("RECIPE_DB_URL", "jdbc:mysql://localhost:3308/recipe_api?useSSL=false&serverTimezone=UTC");
    private static final String USER = System.getenv().getOrDefault("RECIPE_DB_USER", "root");
    private static final String PASSWORD = System.getenv().getOrDefault("RECIPE_DB_PASSWORD", "");

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
