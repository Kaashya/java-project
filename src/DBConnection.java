import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConnection() {
        try {

            Class.forName("com.mysql.cj.jdbc.Driver");  // 👈 ADD HERE

            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/bidholi_ride",
                    "root",
                    "Archi@8799"
            );

            return conn;

        } catch (Exception e) {
            System.out.println(e);
            return null;
        }
    }
}