import java.util.Scanner;

public class LibrarySystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();
        int choice;

        do {
            System.out.println("\n====== DIGITAL LIBRARY SYSTEM ======");
            System.out.println("1. Add User");
            System.out.println("2. Add Book");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. View All Books");
            System.out.println("6. View All Users");
            System.out.println("7. Export Data to Text File");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter User ID: ");
                    String userId = sc.nextLine();
                    System.out.print("Enter User Name: ");
                    String name = sc.nextLine();
                    System.out.print("Is the user a Student or Librarian? (S/L): ");
                    String type = sc.nextLine().trim().toUpperCase();

                    User newUser = type.equals("L")
                            ? new Librarian(userId, name)
                            : new Student(userId, name);
                    library.addUser(newUser);
                }

                case 2 -> {
                    System.out.print("Enter Book ID: ");
                    String bookId = sc.nextLine();
                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Book Author: ");
                    String author = sc.nextLine();
                    Book newBook = new Book(bookId, title, author);
                    library.addBook(newBook);
                }

                case 3 -> {
                    System.out.print("Enter Book ID to Issue: ");
                    String issueId = sc.nextLine();
                    library.issueBook(issueId);
                }

                case 4 -> {
                    System.out.print("Enter Book ID to Return: ");
                    String returnId = sc.nextLine();
                    library.returnBook(returnId);
                }

                case 5 -> library.viewAllBooks();
                case 6 -> library.viewAllUsers();
                case 7 -> library.exportDataToText();
                case 8 -> System.out.println("📕 Exiting... Thank you for using the system!");
                default -> System.out.println("❌ Invalid choice. Try again!");
            }
        } while (choice != 8);

        sc.close();
    }
}
