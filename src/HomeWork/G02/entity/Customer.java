package HomeWork.G02.entity;

import java.util.Scanner;

public class Customer {
    private int customerId;
    private String customerName;
    private String customerEmail;

    public Customer() {
    }

    public Customer(int customerId, String customerName, String customerEmail) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public void inputData(Scanner scanner) {
        intputName(scanner);
        intputEmail(scanner);
    }

    public void intputName(Scanner scanner){
        System.out.println("Enter your name: ");
        do {
            try {
                String name  = scanner.nextLine();
                if (name.isEmpty()) {
                    System.err.println("Name cannot be empty!");
                }else{
                    this.customerName = name;
                    break;
                }
            }catch(Exception e){
                System.err.println(e.getMessage());
            }
        }while (true);
    }

    public void intputEmail(Scanner scanner){
        String regex = "^[a-zA-Z0-9._%-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$";
        System.out.println("Enter your email: ");
        do {
            try {
                String email = scanner.nextLine();
                if (email.matches(regex)) {
                    this.customerEmail = email;
                    break;
                }else{
                    System.err.println("Invalid Email!");
                }
            }catch(Exception e){
                System.err.println(e.getMessage());
            }
        }while (true);
    }


}
