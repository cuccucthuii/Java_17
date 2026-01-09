package ra.presentation;

import ra.business.EmployeeBusiness;
import ra.entity.Employee;

import java.util.List;
import java.util.Scanner;

public class EmployeeManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("***** MENU *****");
            System.out.println("1. Display Employee");
            System.out.println("2. Add Employee");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Check Salary");
            System.out.println("6. Search Employee");
            System.out.println("7. Sort Employee");
            System.out.println("8. Exit");
            System.out.println("Enter your choice: ");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    displayEmployee();
                    break;
                case 2:
                    createEmployee(scanner);
                    break;
                case 3:
                    updateEmployee(scanner);
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    break;
                case 8:
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
            }
        } while (true);
    }

    public static void displayEmployee() {
        List<Employee> list = EmployeeBusiness.findAllEmployees();
        list.forEach(System.out::println);
    }

    public static void createEmployee(Scanner scanner) {
        Employee employee = new Employee();
        employee.inputData(scanner);
        // 2. Gọi business để thực hiện thêm mới
        boolean result = EmployeeBusiness.createEntity(employee);
        if (result) {
            System.out.println("Employee created successfully");
        } else {
            System.out.println("Employee creation failed");
        }
    }

    public static void updateEmployee(Scanner scanner) {
        System.out.println("Nhập vào mã sinh viên: ");
        int empId = Integer.parseInt(scanner.nextLine());
        Employee employee = EmployeeBusiness.findEmployeeById(empId);
        if (employee == null) {
            System.out.println("Employee not found");
            return;
        } else {
            do {
                System.out.println("1. Tên nhân viên");
                System.out.println("2. Tuổi");
                System.out.println("3. Lương");
                System.out.println("4. Trạng Thái");
                System.out.println("5. Thoát");
                System.out.println("Lựa chọn: ");
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        System.out.println("Nhập vào tên mới: ");
                        employee.setEmpName(scanner.nextLine());
                        break;
                    case 2:
                        System.out.println("Nhập vào tuổi mới: ");
                        employee.setAge(Integer.parseInt(scanner.nextLine()));
                        break;
                    case 3:
                        System.out.println("Nhập vào lương mới: ");
                        employee.setSalary(Double.parseDouble(scanner.nextLine()));
                        break;
                    case 4:
                        System.out.println("Nhập vào trạng thái: ");
                        employee.setStatus(Boolean.parseBoolean(scanner.nextLine()));
                        break;
                    case 5:
                        return;
                    default:
                        System.out.println("Invalid choice");
                }
            } while (true);
//            boolean result = EmployeeBusiness.updateEmployeeById(employee);
        }
    }


    public static void deleteEmployee(Scanner scanner) {
        System.out.println("Nhập vào id: ");
        int id = Integer.parseInt(scanner.nextLine());
        Employee employee = EmployeeBusiness.findEmployeeById(id);
        if (employee == null) {
            System.out.println("Employee not found");
            return;
        } else {
            boolean result = EmployeeBusiness.deleteEmplopeeById(id);
            if (result) {
                System.out.println("Employee deleted successfully");
            } else {
                System.out.println("Employee deletion failed");
            }
        }
    }

    public static void getSalaryById(Scanner scanner) {
        System.out.println("Nhập vào ID: ");
        int id = Integer.parseInt(scanner.nextLine());
       double salary = EmployeeBusiness.getEmployeeSalary(id);
        if (salary < 0) {
            System.out.println("Employee not found");
            return;
        }else {

        }
    }
}