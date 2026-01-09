package HomeWork.K02;


import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDB {
    private static final String URL = "jdbc:postgresql://localhost:5432/todo_db";
    private static final String USER_NAME = "postgres";
    private static final String PASSWORD = "000000";

    // 1. Mở kết nối
    public static Connection openconnection() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL, USER_NAME, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace(); // In lỗi ra luôn
        }
        return conn;
    }

    // 2. Đóng Connection và CallableStatement
    public static void closeconnection(Connection conn, CallableStatement cs) {
        try {
            if (cs != null) cs.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        try {
            if (conn != null) conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
