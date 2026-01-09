package HomeWork.G02.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Order {
    private int orderId;
    private int customerId;
    private LocalDate orderDate;
    private BigDecimal totalAmount;

    public Order() {
    }

    public Order(int orderId, int customerId, LocalDate orderDate, BigDecimal totalAmount) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.orderDate = orderDate;
        this.totalAmount = totalAmount;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public void inputData(Scanner scanner) {
        inputCustomerId(scanner);
        inputOrderDate(scanner);
        inputTotalAmount(scanner);
    }

    public void inputCustomerId(Scanner scanner) {
        System.out.println("Enter Customer ID: ");
        do {
            String customerId = scanner.nextLine();
            if (customerId.isEmpty()) {
                System.out.println("Customer ID empty");
            }else{
                this.customerId = Integer.parseInt(customerId);
                break;
            }
        }while (true);
    }

    public void inputOrderDate(Scanner scanner) {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println("Enter Order Date (dd/MM/yyyy): ");
        do {
            try {
                LocalDate orderDate = LocalDate.parse(scanner.nextLine(), dtf);
                this.orderDate = orderDate;
                break;
            }catch (DateTimeParseException e){
                System.err.println("Invalid date format");
            }
        }while (true);
    }

    public void inputTotalAmount(Scanner scanner) {
        System.out.println("Enter Total Amount: ");
        do {
            try {
                String totalAmount = scanner.nextLine();
                if (totalAmount.isEmpty()) {
                    System.err.println("Total Amount empty");
                }else{
                    this.totalAmount = new BigDecimal(totalAmount);
                    break;
                }
            }catch (NumberFormatException e){
                System.err.println("Invalid total amount");
            }
        }while (true);
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId=" + orderId +
                ", customerId=" + customerId +
                ", orderDate=" + orderDate +
                ", totalAmount=" + totalAmount +
                '}';
    }
}
