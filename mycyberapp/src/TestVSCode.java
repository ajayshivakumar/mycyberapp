package src; // Add this line
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TestVSCode {

    public static void main(String[] args) {
        // Hardcoded data for testing the quiz result insertion
        String testUsername = "CyberUser_1";
        int testScore = 9;

        System.out.println("--- Starting Database Operations ---");
        
        // Use try-with-resources to automatically close the Connection object
        try (Connection conn = DBUtil.getConnection()) { 
            
            // 1. Execute INSERT operation (Create)
            insertQuizResult(conn, testUsername, testScore);

            // 2. Execute SELECT operation (Read)
            readAllQuizResults(conn);
            
        } catch (SQLException e) {
            System.err.println("\nDatabase Error occurred. Check your connection URL, credentials, and table name.");
            e.printStackTrace();
        }
    }

    /**
     * Inserts a new quiz result record into the quiz_results table.
     * @param conn The active database connection.
     * @param username The user's name.
     * @param score The quiz score.
     * @throws SQLException If a database access error occurs.
     */
    private static void insertQuizResult(Connection conn, String username, int score) throws SQLException {
        // Using a PreparedStatement is essential to prevent SQL Injection
        String insertSQL = "INSERT INTO quiz_results (username, score) VALUES (?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(insertSQL)) {
            pstmt.setString(1, username);
            pstmt.setInt(2, score);
            
            int rowsAffected = pstmt.executeUpdate();
            System.out.println("\nQuiz result inserted for '" + username + "'. Rows affected: " + rowsAffected);
        }
    }

    /**
     * Reads and prints all records from the quiz_results table.
     * @param conn The active database connection.
     * @throws SQLException If a database access error occurs.
     */
    private static void readAllQuizResults(Connection conn) throws SQLException {
        String selectSQL = "SELECT id, username, score, taken_at FROM quiz_results ORDER BY taken_at DESC";
        
        // Statement and ResultSet are closed automatically by try-with-resources
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(selectSQL)) {

            System.out.println("\n--- All Recent Quiz Results ---");
            System.out.println("ID | USERNAME | SCORE | TAKEN_AT");
            System.out.println("------------------------------------");
            
            while (rs.next()) {
                System.out.printf("%-2d | %-8s | %-5d | %s%n",
                    rs.getInt("id"),
                    rs.getString("username"),
                    rs.getInt("score"),
                    rs.getTimestamp("taken_at")
                );
            }
        }
    }
}