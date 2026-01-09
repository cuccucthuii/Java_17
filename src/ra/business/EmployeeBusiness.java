package ra.business;

import ra.util.ConnectionDB;
import ra.entity.Employee;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeBusiness {
    public static List<Employee> findAllEmployees() {
        Connection conn = null;
        CallableStatement callSt = null;
        List<Employee> employees = null;
        try {
            conn = ConnectionDB.openconnection();
            callSt = conn.prepareCall("{call find_all_employee()}");

            boolean hasData = callSt.execute();
            if (hasData) {
                employees = new ArrayList<>();
                ResultSet rs = callSt.getResultSet();
                while (rs.next()) {
                    Employee employee = new Employee();
                    employee.setEmpId(rs.getInt("emp_id"));
                    employee.setEmpName(rs.getString("emp_name"));
                    employee.setAge(rs.getInt("emp_age"));
                    employee.setSalary(rs.getDouble("emp_salary"));
                    employee.setStatus(rs.getBoolean("emp_status"));
                    employees.add(employee);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }finally {
            ConnectionDB.closeconnection(conn,callSt);
        }
        return employees;
    }

    public static boolean createEntity(Employee employee) {
        Connection conn = null;
        CallableStatement callSt = null;
        try {
            conn = ConnectionDB.openconnection();
            callSt = conn.prepareCall("call create_employee(?,?,?)");
            // 1. Xet gia trị cho tham số truyền vào
            callSt.setString(1, employee.getEmpName());
            callSt.setInt(2, employee.getAge());
            callSt.setBigDecimal(3, BigDecimal.valueOf(employee.getSalary()));
            callSt.execute();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            ConnectionDB.closeconnection(conn,callSt);
        }
        return false;
    }

    public static Employee findEmployeeById(int empId) {
        Connection conn = null;
        CallableStatement callSt = null;
        Employee employee = null;
        try{
            conn = ConnectionDB.openconnection();
            callSt = conn.prepareCall("{call find_employee_by_id(?)}");
            // Đăng ký kiểu dữ liệu cho giá trị trả ra
//            callSt.registerOutParameter(2,Types.OTHER);
            // Sét giá trị cho tham số truyền vào
            callSt.setInt(1, empId);

            boolean hasData = callSt.execute();
            if (hasData) {
                ResultSet rs = callSt.getResultSet();
                if (rs.next()) {
                    employee = new Employee();
                    employee.setEmpId(rs.getInt("emp_id"));
                    employee.setEmpName(rs.getString("emp_name"));
                    employee.setAge(rs.getInt("emp_age"));
                    employee.setSalary(rs.getDouble("emp_salary"));
                    employee.setStatus(rs.getBoolean("emp_status"));

                }
            }

        }catch (Exception e){
            e.printStackTrace();
        }finally {
            ConnectionDB.closeconnection(conn,callSt);
        }
        return employee;
    }

    public static boolean updateEmployeeById(Employee employee) {
        Connection conn = null;
        CallableStatement callSt = null;
        try {
            conn = ConnectionDB.openconnection();
            callSt = conn.prepareCall("call update_employee(?,?,?,?)");
            callSt.setInt(1, employee.getEmpId());
            callSt.setString(2, employee.getEmpName());
            callSt.setInt(3, employee.getAge());
            callSt.setBigDecimal(4, BigDecimal.valueOf(employee.getSalary()));
            callSt.setBoolean(5, employee.isStatus());
            callSt.execute();
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            ConnectionDB.closeconnection(conn,callSt);
        }
        return false;
    }

    public static boolean deleteEmplopeeById(int empId) {
        Connection conn = null;
        CallableStatement callSt = null;
        try {
            conn = ConnectionDB.openconnection();
            callSt = conn.prepareCall("call delete_employee(?)");
            callSt.setInt(1, empId);
            callSt.execute();
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            ConnectionDB.closeconnection(conn,callSt);
        }
        return false;
    }

    public static double getEmployeeSalary(int empId) {
        Connection conn = null;
        CallableStatement callSt = null;
        try {
            conn = ConnectionDB.openconnection();
            callSt = conn.prepareCall("{? = call get_employee_salary(?)}");
            // dang ky kieu du lieu tra ra
            callSt.registerOutParameter(1, Types.NUMERIC);
            // set gia tri tham so vao
            callSt.setInt(2, empId);
            callSt.execute();
            return  callSt.getDouble(1);
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            ConnectionDB.closeconnection(conn,callSt);
        }
        return 0;
    }
}
