package HomeWork.G01;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("******************** BOOK MANAGEMENT ****************");
            System.out.println("1. List all books");
            System.out.println("2. Add new book");
            System.out.println("3. Update book");
            System.out.println("4. Delete book");
            System.out.println("5. Find books by author");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.err.println("Invalid input! Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    displayAllBooks();
                    break;
                case 2:
                    createBook(scanner);
                    break;
                case 3:
                    updateBook(scanner);
                    break;
                case 4:
                    deleteBook(scanner);
                    break;
                case 5:
                    findBooksByAuthor(scanner);
                    break;
                case 6:
                    System.out.println("Exiting program...");
                    System.exit(0);
                    break;
                default:
                    System.err.println("Choice must be 1-6!");
            }

        } while (true);
    }

    public static void displayAllBooks() {
        List<Book> list = BookManager.listAllBooks();
        if (list.isEmpty()) {
            System.out.println("No books found!");
        } else {
            list.forEach(System.out::println);
        }
    }

    public static void createBook(Scanner scanner) {
        Book book = new Book();
        book.inputData(scanner);

        boolean result = BookManager.addBook(book);
        if (!result) {
            System.err.println("Failed to add book!");
        }else{
            System.out.println("Book added!");
        }
    }

    public static void updateBook(Scanner scanner) {
        System.out.print("Enter book ID to update: ");
        int id = Integer.parseInt(scanner.nextLine());
        Book book = BookManager.existsBookById(id);
        if (book == null) {
            System.err.println("Book ID " + id + " not found!");
            return;
        }

        System.out.println("Enter new book details:");
        book.inputData(scanner);

        boolean result = BookManager.updateBook(id, book);
        if (!result) {
            System.err.println("Update failed!");
        }
    }

    public static void deleteBook(Scanner scanner) {
        System.out.print("Enter book ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine());
        Book book = BookManager.existsBookById(id);
        if (book == null) {
            System.err.println("Book ID " + id + " not found!");
            return;
        }

        boolean result = BookManager.deleteBook(id);
        if (!result) {
            System.err.println("Delete failed!");
        }
    }

    public static void findBooksByAuthor(Scanner scanner) {
        System.out.print("Enter author name to search: ");
        String author = scanner.nextLine();
        List<Book> list = BookManager.findBooksByAuthor(author);
        if (list.isEmpty()) {
            System.err.println("No books found for author: " + author);
        } else {
            list.forEach(System.out::println);
        }
    }
}
