package ra.entity;

import java.util.Scanner;

public class Employee {
    private int empId;
    private String empName;
    private int age;
    private double salary;
    private boolean status;

    public Employee() {
    }

    public Employee(int empId, String empName, int age, double salary, boolean status) {
        this.empId = empId;
        this.empName = empName;
        this.age = age;
        this.salary = salary;
        this.status = status;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void inputData(Scanner scanner){
        System.out.println("Nhập vào tên nhân viên: ");
        this.empName = scanner.nextLine();
        System.out.println("Nhập vào tuổi nhân viên: ");
        this.age = Integer.parseInt(scanner.nextLine());
        System.out.println("Nhập vào lương nhân viên: ");
        this.salary = Double.parseDouble(scanner.nextLine());
    }

    @Override
    public String toString() {
        return String.format("ID: %d - Name: %s - Age: %d - Salary: %f - Status: %s", empId, empName, age, salary, status?"Đang làm":"Nghỉ");
    }
}
