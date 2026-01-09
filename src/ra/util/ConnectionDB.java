package ra.util;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDB {
    private static final String URL = "jdbc:postgresql://localhost:5432/student_management_db";
    private static final String USER_NAME = "postgres";
    private static final String PASSWORD = "000000";

    //1. Mở kết nối  -> Connection
    public static Connection openconnection() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL, USER_NAME, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace(); // In nội dung thông báo lỗi
        }
        return conn;
    }

    //2. Đóng các kết nối sau khi làm việc xong
    public static void closeconnection(Connection conn, CallableStatement callSt) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
