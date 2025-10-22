import java.sql.*;

public class PasswordCheckerDB {
    public static void main(String[] args) {
        String password = "Ajay@123";
        String strength = "Strong";

        try (Connection conn = DBUtil.getConnection()) {
            String sql = "INSERT INTO password_checks (password, strength) VALUES (?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, password);
            pstmt.setString(2, strength);
            pstmt.executeUpdate();
            System.out.println("Password check saved!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}