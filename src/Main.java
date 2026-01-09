import org.postgresql.Driver;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Đăng ký Driver
        try{
            Class.forName("org.postgresql.Driver");

            // Mở kết nối

            Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/rikkeiacademy","postgres","000000");
            if (conn != null) {
                System.out.println("Connected to PostgreSQL database.");
            }else{
                System.out.println("Failed to Connect to PostgreSQL database.");
            }

        }catch (ClassNotFoundException | SQLException e){
            throw  new RuntimeException(e);
        }
    }
}