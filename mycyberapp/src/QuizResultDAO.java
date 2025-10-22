package src;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles all database communication for the quiz_results table.
 * It uses the DBUtil for connection and the QuizResult model for data transfer.
 */
public class QuizResultDAO {

    /**
     * Saves a new quiz result to the database using a prepared statement.
     * @param result The QuizResult object containing username and score.
     * @throws SQLException If the SQL operation fails.
     */
    public void saveResult(QuizResult result) throws SQLException {
        // Using PreparedStatement prevents SQL injection
        String insertSQL = "INSERT INTO quiz_results (username, score) VALUES (?, ?)";
        
        // Use try-with-resources to ensure connection and statement are closed
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(insertSQL)) {
            
            pstmt.setString(1, result.getUsername());
            pstmt.setInt(2, result.getScore());
            
            int rowsAffected = pstmt.executeUpdate();
            System.out.println("DAO: Successfully inserted quiz result. Rows affected: " + rowsAffected);
        }
    }

    /**
     * Retrieves all quiz results from the database, ordered by the latest attempt.
     * @return A list of QuizResult objects.
     * @throws SQLException If the SQL operation fails.
     */
    public List<QuizResult> getAllResults() throws SQLException {
        List<QuizResult> results = new ArrayList<>();
        String selectSQL = "SELECT id, username, score, taken_at FROM quiz_results ORDER BY taken_at DESC";
        
        // Use try-with-resources to ensure connection, statement, and result set are closed
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(selectSQL)) {

            while (rs.next()) {
                // Map the database row to the QuizResult model object
                QuizResult result = new QuizResult(
                    rs.getInt("id"),
                    rs.getString("username"),
                    rs.getInt("score"),
                    rs.getTimestamp("taken_at")
                );
                results.add(result);
            }
        }
        return results;
    }
}