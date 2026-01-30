
package src;

import java.util.Scanner;

public class LibrarySystem {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== LIBRARY SYSTEM ===");
            System.out.println("1. Add Book");
            System.out.println("2. Register Member");
            System.out.println("3. Display Books");
            System.out.println("4. Search Book");
            System.out.println("5. Borrow Book");
            System.out.println("6. Return Book");
            System.out.println("7. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("ISBN: ");
                    String isbn = scanner.nextLine();
                    System.out.print("Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Author: ");
                    String author = scanner.nextLine();
                    System.out.print("Genre: ");
                    String genre = scanner.nextLine();
                    library.addBook(new Book(isbn, title, author, genre));
                    break;

                case 2:
                    System.out.print("Member ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Contact: ");
                    String contact = scanner.nextLine();
                    library.registerMember(new Member(id, name, contact));
                    break;

                case 3:
                    library.displayAllBooks();
                    break;

                case 4:
                    System.out.print("Keyword: ");
                    library.searchBooks(scanner.nextLine());
                    break;

                case 5:
                    System.out.print("Member ID: ");
                    String mId = scanner.nextLine();
                    System.out.print("ISBN: ");
                    String bId = scanner.nextLine();
                    library.borrowBook(mId, bId);
                    break;

                case 6:
                    System.out.print("Member ID: ");
                    String rmId = scanner.nextLine();
                    System.out.print("ISBN: ");
                    String rbId = scanner.nextLine();
                    library.returnBook(rmId, rbId);
                    break;

                case 7:
                    System.exit(0);
            }
        }
    }
}
