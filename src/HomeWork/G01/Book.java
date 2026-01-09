package HomeWork.G01;


import java.util.Scanner;

public class Book {
    private int id;
    private String title;
    private String author;
    private int publishedYear;
    private double price;

    public Book() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPublishedYear() {
        return publishedYear;
    }

    public void setPublishedYear(int publishedYear) {
        this.publishedYear = publishedYear;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void inputData(Scanner scanner) {
        titleInput(scanner);
        authorInput(scanner);
        yearInput(scanner);
        priceInput(scanner);
    }

    public void titleInput(Scanner scanner) {
        System.out.print("Enter title: ");
        do {
            String t = scanner.nextLine().trim();
            if (!t.isEmpty()) {
                this.title = t;
                break;
            } else {
                System.err.println("Title cannot be empty!");
            }
        } while (true);
    }

    public void authorInput(Scanner scanner) {
        System.out.print("Enter author: ");
        do {
            String a = scanner.nextLine().trim();
            if (!a.isEmpty()) {
                this.author = a;
                break;
            } else {
                System.err.println("Author cannot be empty!");
            }
        } while (true);
    }

    public void yearInput(Scanner scanner) {
        System.out.print("Enter published year: ");
        do {
            try {
                String yStr = scanner.nextLine().trim();
                int y = Integer.parseInt(yStr);
                if (y > 0) {
                    this.publishedYear = y;
                    break;
                } else {
                    System.err.println("Year must be positive!");
                }
            } catch (NumberFormatException e) {
                System.err.println("Invalid year format!");
            }
        } while (true);
    }

    public void priceInput(Scanner scanner) {
        System.out.print("Enter price: ");
        do {
            try {
                String pStr = scanner.nextLine().trim();
                double p = Double.parseDouble(pStr);
                if (p >= 0) {
                    this.price = p;
                    break;
                } else {
                    System.err.println("Price must be non-negative!");
                }
            } catch (NumberFormatException e) {
                System.err.println("Invalid price format!");
            }
        } while (true);
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", publishedYear=" + publishedYear +
                ", price=" + price +
                '}';
    }
}
