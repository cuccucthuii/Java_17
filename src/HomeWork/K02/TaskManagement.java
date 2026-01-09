package HomeWork.K02;

import java.sql.*;

public class TaskManagement {

    public static boolean addTask(Task task) {
        Connection conn = null;
        CallableStatement cs = null;
        try {
            conn = ConnectionDB.openconnection();
            cs = conn.prepareCall("call add_task(?, ?)");
            cs.setString(1, task.getTaskName());
            cs.setString(2, task.getStatus());
            cs.execute(); System.out.println("Add task success");
            return true;
        } catch (Exception e) {
            System.out.println("Add task failed");
        } finally {
            ConnectionDB.closeconnection(conn, cs);
        }
        return false;
    }

    public void listTasks() {
        Connection conn = null;
        CallableStatement cs = null;
        try {
            conn = ConnectionDB.openconnection();
            cs = conn.prepareCall("{ call list_tasks() }");
            ResultSet rs = cs.executeQuery();
            while (rs.next()) {
                System.out.println(
                        "ID: " + rs.getInt("id") +
                                " | Name: " + rs.getString("task_name") +
                                " | Status: " + rs.getString("status")
                );
            }
        } catch (Exception e) {
            System.out.println("List task error");
        } finally {
            ConnectionDB.closeconnection(conn, cs);
        }
    }

    public void updateTaskStatus(int taskId, String status) {
        Connection conn = null;
        CallableStatement cs = null;
        try {
            conn = ConnectionDB.openconnection();
            cs = conn.prepareCall(" call update_task_status(?, ?) ");
            cs.setInt(1, taskId);
            cs.setString(2, status);
            cs.execute();
            System.out.println("Update success");
        } catch (Exception e) {
            System.out.println("Update failed");
        } finally {
            ConnectionDB.closeconnection(conn, cs);
        }
    }

    public void deleteTask(int taskId) {
        Connection conn = null;
        CallableStatement cs = null;
        try {
            conn = ConnectionDB.openconnection();
            cs = conn.prepareCall("call delete_task(?) ");
            cs.setInt(1, taskId);
            cs.execute();
            System.out.println("Delete success");
        } catch (Exception e) {
            System.out.println("Delete failed");
        } finally {
            ConnectionDB.closeconnection(conn, cs);
        }
    }

    public void searchTaskByName(String name) {
        Connection conn = null;
        CallableStatement cs = null;
        try {
            conn = ConnectionDB.openconnection();
            cs = conn.prepareCall("{call search_task_by_name(?) }");
            cs.setString(1, name);
            ResultSet rs = cs.executeQuery();
            while (rs.next()) {
                System.out.println(
                        "ID: " + rs.getInt("id") +
                                " | Name: " + rs.getString("task_name") +
                                " | Status: " + rs.getString("status")
                );
            }
        } catch (Exception e) {
            System.out.println("Search error");
        } finally {
            ConnectionDB.closeconnection(conn, cs);
        }
    }

    public void taskStatistics() {
        Connection conn = null;
        CallableStatement cs = null;
        try {
            conn = ConnectionDB.openconnection();
            cs = conn.prepareCall("{ call task_statistics() }");
            ResultSet rs = cs.executeQuery();
            while (rs.next()) {
                System.out.println(
                        "Status: " + rs.getString("status") +
                                " | Total: " + rs.getLong("total")
                );
            }
        } catch (Exception e) {
            System.out.println("Statistic error");
        } finally {
            ConnectionDB.closeconnection(conn, cs);
        }
    }
}
