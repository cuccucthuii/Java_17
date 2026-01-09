package HomeWork.G02;

import HomeWork.G02.business.Management;
import HomeWork.G02.entity.Customer;
import HomeWork.G02.entity.Order;
import HomeWork.G02.entity.Product;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Management pm = new Management();
        Scanner scanner = new Scanner(System.in);
        int choiceMenu = 0;
        do {
            System.out.println("*********** MENU ***********");
            System.out.println("1. Add Product");
            System.out.println("2. Update Customer");
            System.out.println("3. Create Order");
            System.out.println("4. Display Order");
            System.out.println("5. Search By Customer");
            System.out.println("0. Exit");
            System.out.println("Enter your choice: ");
            try {
                choiceMenu = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid choice");
            }
            switch (choiceMenu) {
                case 1:
                    createProduct(scanner);
                    break;
                case 2:
                    updateCustomer(scanner);
                    break;
                case 3:
                    createOrder(scanner);
                    break;
                case 4:
                    displayOrder();
                    break;
                case 5:
                    findOrderByCustomerId(scanner);
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    System.exit(0);
                    break;
                default:
                    System.err.println("Enter 0 - 5");
            }
        } while (true);
    }

    public static void createProduct(Scanner scanner) {
        Product product = new Product();
        System.out.println("Enter Information Product");
        do {
            try {
                product.inputData(scanner);
                if (Management.existNameProduct(product.getProductName())) {
                    System.err.println("Product already exists");
                    continue;
                } else {
                    boolean result = Management.createProduct(product);
                    if (result) {
                        System.out.println("Product Created!");
                        break;
                    } else {
                        System.out.println("Product Not Created!");
                        break;
                    }
                }
            } catch (Exception e) {
                System.out.println("Invalid Input");
            }
        } while (true);
    }

    public static void updateCustomer(Scanner scanner) {
        System.out.println("Enter customer ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        Customer customer = Management.findCustomerById(id);
        if (customer == null) {
            System.out.println("Customer Not Found!");
            return;
        } else {
            int choice = 0;
            boolean isExit = true;
            do {
                System.out.println("Choice Update!");
                System.out.println("1. Name");
                System.out.println("2. Email");
                System.out.println("3. Exit ");
                System.out.println("Enter your choice: ");
                try {
                    choice = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.err.println("Please enter a valid choice");
                }
                switch (choice) {
                    case 1:
                        System.out.println("INPUT NEW NAME");
                        customer.intputName(scanner);
                        break;
                    case 2:
                        System.out.println("INPUT NEW EMAIL");
                        customer.intputEmail(scanner);
                        break;
                    case 3:
                        isExit = false;
                        break;
                    default:
                        System.err.println("Enter 0 - 3");
                }
            } while (false);
        }
        boolean result = Management.updateProduct(customer);
        if (result) {
            System.out.println("Update successful!");
        } else {
            System.out.println("Update failed!");
        }
    }

    public static void createOrder(Scanner scanner) {
        System.out.println("Create Order");
        Order order = new Order();
        order.inputData(scanner);
        Customer customer = Management.findCustomerById(order.getCustomerId());
        if (customer == null) {
            System.err.println("Customer Not Found!");
            return;
        }
        boolean result = Management.createOrder(order);
        if (result) {
            System.out.println("Order Created!");
        }else{
            System.out.println("Order Not Created!");
        }
    }

    public static void displayOrder() {
        List<Order> list = Management.listAllOrders();
        list.forEach(System.out::println);
    }

    public static void findOrderByCustomerId(Scanner scanner) {
        System.out.println("Enter Customer ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        List<Order> orders = Management.findOrderByCustomerId(id);
        if (orders.size() <= 0) {
            System.out.println("Order Not Found!");
            return;
        }
        orders.forEach(System.out::println);
    }

}

