package HomeWork.G01;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class BookManager {

    public static boolean addBook(Book book) {
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = ConnectionDB.openConnection();
            stmt = conn.prepareCall("CALL add_book(?, ?, ?, ?)");
            stmt.setString(1, book.getTitle());
            stmt.setString(2, book.getAuthor());
            stmt.setInt(3, book.getPublishedYear());
            stmt.setBigDecimal(4, BigDecimal.valueOf(book.getPrice()));
            stmt.execute();
            System.out.println("Book added successfully!");
            return true;
        } catch (Exception e) {
            System.err.println("Add book failed!");
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn, stmt);
        }
        return false;
    }

    public static boolean updateBook(int id, Book book) {
        if (existsBookById(id) == null) {
            System.err.println("Book with ID " + id + " does not exist!");
            return false;
        }
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = ConnectionDB.openConnection();
            stmt = conn.prepareCall("CALL update_book(?, ?, ?, ?, ?)");
            stmt.setInt(1, id);
            stmt.setString(2, book.getTitle());
            stmt.setString(3, book.getAuthor());
            stmt.setInt(4, book.getPublishedYear());
            stmt.setBigDecimal(5, BigDecimal.valueOf(book.getPrice()));
            stmt.execute();
            System.out.println("Book updated successfully!");
            return true;
        } catch (Exception e) {
            System.err.println("Update book failed!");
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn, stmt);
        }
        return false;
    }

    public static boolean deleteBook(int id) {
        if (existsBookById(id) == null) {
            System.err.println("Book with ID " + id + " does not exist!");
            return false;
        }
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = ConnectionDB.openConnection();
            stmt = conn.prepareCall("CALL delete_book(?)");
            stmt.setInt(1, id);
            stmt.execute();
            System.out.println("Book deleted successfully!");
            return true;
        } catch (Exception e) {
            System.err.println("Delete book failed!");
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn, stmt);
        }
        return false;
    }

    public static List<Book> listAllBooks() {
        List<Book> list = new ArrayList<>();
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = ConnectionDB.openConnection();
            stmt = conn.prepareCall("SELECT * FROM list_books()");
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Book book = new Book();
                book.setId(rs.getInt("id"));
                book.setTitle(rs.getString("title"));
                book.setAuthor(rs.getString("author"));
                book.setPublishedYear(rs.getInt("published_year"));
                book.setPrice(rs.getDouble("price"));
                list.add(book);
            }
        } catch (Exception e) {
            System.err.println("List books failed!");
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn, stmt);
        }
        return list;
    }

    public static List<Book> findBooksByAuthor(String author) {
        List<Book> list = new ArrayList<>();
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = ConnectionDB.openConnection();
            stmt = conn.prepareCall("{ call find_books_by_author(?)}");
            stmt.setString(1, author);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Book book = new Book();
                book.setId(rs.getInt("id"));
                book.setTitle(rs.getString("title"));
                book.setAuthor(rs.getString("author"));
                book.setPublishedYear(rs.getInt("published_year"));
                book.setPrice(rs.getDouble("price"));
                list.add(book);
            }
        } catch (Exception e) {
            System.err.println("Find books by author failed!");
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn, stmt);
        }
        return list;
    }

    public static Book existsBookById(int id) {
        List<Book> books = listAllBooks();
        for (Book b : books) {
            if (b.getId() == id) return b;
        }
        return null;
    }
}
