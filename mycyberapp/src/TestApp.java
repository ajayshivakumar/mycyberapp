package src;

import java.sql.SQLException;
import java.util.List;

/**
 * Main application class to demonstrate the Quiz feature integration.
 * This coordinates the flow between the application and the DAO layer.
 */
public class TestApp {

    public static void main(String[] args) {
        
        // 1. Create the DAO instance
        QuizResultDAO dao = new QuizResultDAO();
        
        // Sample data to be inserted (Simulating a user completing the 'Cyber Quiz')
        QuizResult newResult = new QuizResult("CyberGuard_User", 10); 

        try {
            System.out.println("--- Starting Quiz Database Operations ---");
            
            // A. Execute INSERT operation (Create)
            dao.saveResult(newResult);

            // B. Execute SELECT operation (Read)
            List<QuizResult> allResults = dao.getAllResults();
            
            // C. Display results retrieved from the database
            System.out.println("\n--- All Recent Quiz Results ---");
            System.out.println("ID | USERNAME | SCORE | TAKEN_AT");
            System.out.println("------------------------------------");
            
            // Use the toString() method implemented in QuizResult.java for clean output
            for (QuizResult result : allResults) {
                System.out.println(result);
            }

        } catch (SQLException e) {
            System.err.println("\nFATAL ERROR: Could not complete database operations.");
            System.err.println("Check: 1. MySQL Server is running. 2. Credentials in DBUtil.java.");
            e.printStackTrace();
        }
    }
}