import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection connect() {
        try {
            // 🔴 THIS LINE IS THE FIX
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/bugtracker?useSSL=false&serverTimezone=UTC",
                "root",
                "root123"
            );

            System.out.println("✅ Database Connected");
            return con;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}