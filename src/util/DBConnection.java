package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.io.FileInputStream;

public class DBConnection {

    private static String URL;
    private static String USER;
    private static String PASSWORD;

    // ─── Load credentials from config.properties ─────────────────────
    static {
        try {
            Properties props = new Properties();
            FileInputStream fis = new FileInputStream("config.properties");
            props.load(fis);
            URL      = props.getProperty("DB_URL");
            USER     = props.getProperty("DB_USER");
            PASSWORD = props.getProperty("DB_PASSWORD");
            fis.close();
        } catch (Exception e) {
            System.err.println("❌ Could not load config.properties: " + e.getMessage());
        }
    }
    // ─────────────────────────────────────────────────────────────────

    private static Connection connection = null;

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                Class.forName("org.postgresql.Driver");
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("✅ Neon DB connected successfully.");
            } catch (ClassNotFoundException e) {
                throw new SQLException("PostgreSQL JDBC Driver not found. Add it to /lib/", e);
            }
        }
        return connection;
    }

    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("🔌 Database connection closed.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}