import java.io.*;
import java.util.*;

public class Library implements Serializable {
    private static final long serialVersionUID = 1L;

    private List<Book> books;
    private List<User> users;

    public Library() {
        books = new ArrayList<>();
        users = new ArrayList<>();
        loadData();
    }

    // ✅ Add new book
    public void addBook(Book book) {
        books.add(book);
        saveData();
        System.out.println("✅ Book added successfully!");
    }

    // ✅ Add new user
    public void addUser(User user) {
        users.add(user);
        saveData();
        System.out.println("✅ User added successfully!");
    }

    // ✅ Find a book by ID
    public Book findBookById(String bookId) {
        for (Book b : books) {
            if (b.getBookId().equals(bookId)) {
                return b;
            }
        }
        return null;
    }

    // ✅ Issue book
    public void issueBook(String bookId) {
        Book b = findBookById(bookId);
        if (b != null && b.isAvailable()) {
            b.setAvailable(false);
            saveData();
            System.out.println("📗 Book issued successfully!");
        } else {
            System.out.println("❌ Book not available or invalid ID!");
        }
    }

    // ✅ Return book
    public void returnBook(String bookId) {
        Book b = findBookById(bookId);
        if (b != null && !b.isAvailable()) {
            b.setAvailable(true);
            saveData();
            System.out.println("📘 Book returned successfully!");
        } else {
            System.out.println("❌ Invalid Book ID or already returned!");
        }
    }

    // ✅ View all books
    public void viewAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books found!");
            return;
        }
        for (Book b : books) {
            System.out.println(b);
        }
    }

    // ✅ View all users
    public void viewAllUsers() {
        if (users.isEmpty()) {
            System.out.println("No users found!");
            return;
        }
        for (User u : users) {
            System.out.println(u);
        }
    }

    // ✅ Export data to text files
    public void exportDataToText() {
        try (PrintWriter bookWriter = new PrintWriter("BooksData.txt");
             PrintWriter userWriter = new PrintWriter("UsersData.txt")) {

            bookWriter.println("------ Library Books ------");
            for (Book b : books) {
                bookWriter.println("Book ID: " + b.getBookId());
                bookWriter.println("Title: " + b.getTitle());
                bookWriter.println("Author: " + b.getAuthor());
                bookWriter.println("Available: " + b.isAvailable());
                bookWriter.println("---------------------------");
            }

            userWriter.println("------ Library Users ------");
            for (User u : users) {
                userWriter.println("User ID: " + u.getUserId());
                userWriter.println("Name: " + u.getName());
                userWriter.println("---------------------------");
            }

            System.out.println("✅ Data exported successfully to BooksData.txt and UsersData.txt!");

        } catch (Exception e) {
            System.out.println("❌ Error exporting data: " + e.getMessage());
        }
    }

    // ✅ Save data using serialization
    private void saveData() {
        try (ObjectOutputStream oos1 = new ObjectOutputStream(new FileOutputStream("books.dat"));
             ObjectOutputStream oos2 = new ObjectOutputStream(new FileOutputStream("users.dat"))) {
            oos1.writeObject(books);
            oos2.writeObject(users);
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // ✅ Load data using deserialization
    private void loadData() {
        try (ObjectInputStream ois1 = new ObjectInputStream(new FileInputStream("books.dat"));
             ObjectInputStream ois2 = new ObjectInputStream(new FileInputStream("users.dat"))) {
            books = (List<Book>) ois1.readObject();
            users = (List<User>) ois2.readObject();
        } catch (Exception e) {
            books = new ArrayList<>();
            users = new ArrayList<>();
        }
    }
}
