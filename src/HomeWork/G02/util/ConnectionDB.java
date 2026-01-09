package HomeWork.G02.util;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionDB {
    private static final String URL = "jdbc:postgresql://localhost:5432/shop_db";
    private static final String USER = "postgres";
    private static final String PASSWORD = "000000";

    // open connection
    public static Connection openConnection() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        }catch (Exception e){
            e.printStackTrace();
        }
        return conn;
    }

    // Close Connection
    public static void closeConnection(Connection conn, CallableStatement callSt){
        if (conn != null) {
            try {
                conn.close();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
    }

}
