package HomeWork.G02.business;

import HomeWork.G02.entity.Customer;
import HomeWork.G02.entity.Order;
import HomeWork.G02.entity.Product;
import HomeWork.G02.util.ConnectionDB;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Management {

    public static boolean createProduct(Product product) {
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = ConnectionDB.openConnection();
            stmt = conn.prepareCall("Call insert_product(?,?)");
            stmt.setString(1, product.getProductName());
            stmt.setBigDecimal(2, product.getProductPrice());
            stmt.execute();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn, stmt);
        }
        return false;
    }

    public static boolean existNameProduct(String productName) {
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = ConnectionDB.openConnection();
            stmt = conn.prepareCall("{? = Call find_product_by_name(?)}");
            stmt.registerOutParameter(1, Types.INTEGER); // Đăng ký cho kiểu dữ liệu trả về trong SQL
            stmt.setString(2, productName);
            stmt.execute();
            int count = stmt.getInt(1);
            if (count >= 1) {
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn, stmt);
        }
        return false;
    }

    public static boolean updateProduct(Customer customer) {
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = ConnectionDB.openConnection();
            stmt = conn.prepareCall("Call update_customer_by_id(?,?,?)");
            stmt.setInt(1, customer.getCustomerId());
            stmt.setString(2, customer.getCustomerName());
            stmt.setString(3, customer.getCustomerEmail());
            stmt.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn, stmt);
        }
        return false;
    }

    public static Customer findCustomerById(int customerId) {
        Connection conn = null;
        CallableStatement stmt = null;
        Customer customer = null;
        try {
            conn = ConnectionDB.openConnection();
            stmt = conn.prepareCall("{Call find_customer_by_id(?)}");
            stmt.setInt(1, customerId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                customer = new Customer();
                customer.setCustomerId(rs.getInt("customer_id"));
                customer.setCustomerName(rs.getString("customer_name"));
                customer.setCustomerEmail(rs.getString("customer_email"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn, stmt);
        }
        return customer;
    }

    public static boolean createOrder(Order order) {
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = ConnectionDB.openConnection();
            stmt = conn.prepareCall("call create_order(?,?,?)");
            stmt.setInt(1, order.getCustomerId());
            LocalDate orderDate = order.getOrderDate();
            stmt.setDate(2, Date.valueOf(orderDate));
            stmt.setBigDecimal(3,order.getTotalAmount());
            stmt.execute();
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            ConnectionDB.closeConnection(conn, stmt);
        }
        return false;
    }

    public static List<Order> listAllOrders() {
        Connection conn = null;
        CallableStatement stmt = null;
        List<Order> orders = new ArrayList<>();
        try {
            conn = ConnectionDB.openConnection();
            stmt = conn.prepareCall("{Call get_all_order_customer()}");
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Order order = new Order();
                order.setOrderId(rs.getInt("order_id"));
                order.setCustomerId(rs.getInt("customer_id"));
                order.setOrderDate(LocalDate.parse(rs.getString("order_date")));
                order.setTotalAmount(rs.getBigDecimal("total_amount"));
                orders.add(order);
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            ConnectionDB.closeConnection(conn, stmt);
        }
        return orders;
    }

    public static List<Order> findOrderByCustomerId(int customerId) {
        Connection conn = null;
        CallableStatement stmt = null;
        List<Order> orders = new ArrayList<>();
        try {
            conn = ConnectionDB.openConnection();
            stmt = conn.prepareCall("{Call get_order_by_customer_id(?)}");
            stmt.setInt(1, customerId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Order order = new Order();
                order.setOrderId(rs.getInt("order_id"));
                order.setCustomerId(rs.getInt("customer_id"));
                order.setOrderDate(LocalDate.parse(rs.getString("order_date")));
                order.setTotalAmount(rs.getBigDecimal("total_amount"));
                orders.add(order);
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            ConnectionDB.closeConnection(conn, stmt);
        }
        return orders;
    }
}
