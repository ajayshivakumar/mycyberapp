package src;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {

    // --- CONFIGURE YOUR DATABASE HERE ---
    private static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String DB_URL = "jdbc:mysql://localhost:3306/my_cyber_guard_db"; 
    
    // CRITICAL: REPLACE WITH YOUR ACTUAL CREDENTIALS
    private static final String USER = "your_db_username"; 
    private static final String PASS = "your_db_password"; 

    /**
     * Establishes and returns a new database connection.
     * @return A new Connection object.
     * @throws SQLException If the connection fails.
     */
    public static Connection getConnection() throws SQLException {
        try {
            // 1. Load the JDBC driver class
            Class.forName(JDBC_DRIVER);
        } catch (ClassNotFoundException e) {
            // This error was previously seen and is handled here
            System.err.println("FATAL: MySQL JDBC Driver not found. Check lib folder.");
            throw new SQLException("JDBC Driver Initialization Error", e);
        }
        
        // 2. Establish and return the connection
        // This is the functional code that replaces the 'Unimplemented' placeholder.
        return DriverManager.getConnection(DB_URL, USER, PASS);
    }
}