import java.sql.*;

public class DBUtil {
    private static final String URL = "jdbc:mysql://localhost:3306/cyberapp";
    private static final String USER = "root";
    private static final String PASSWORD = "ajaysivakumar@1";

    public static Connection getConnection() throws SQLException, ClassNotFoundException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}