
package src;

import java.time.LocalDate;
import java.util.*;

public class Library {
    private Map<String, Book> books;
    private Map<String, Member> members;

    public Library() {
        books = new HashMap<>();
        members = new HashMap<>();
    }

    public void addBook(Book book) {
        if (books.containsKey(book.getIsbn())) {
            System.out.println("Book already exists!");
            return;
        }
        books.put(book.getIsbn(), book);
    }

    public void registerMember(Member member) {
        members.put(member.getMemberId(), member);
    }

    public Book findBook(String isbn) {
        return books.get(isbn);
    }

    public Member findMember(String memberId) {
        return members.get(memberId);
    }

    public void borrowBook(String memberId, String isbn) {
        Member member = findMember(memberId);
        Book book = findBook(isbn);

        if (member == null || book == null || !book.isAvailable()) {
            System.out.println("Borrowing failed!");
            return;
        }

        if (member.borrowBook(book)) {
            book.markBorrowed(LocalDate.now().plusDays(14));
            System.out.println("Book borrowed successfully!");
        }
    }

    public void returnBook(String memberId, String isbn) {
        Member member = findMember(memberId);
        Book book = findBook(isbn);

        if (member != null && book != null && member.returnBook(book)) {
            book.markReturned();
            System.out.println("Book returned successfully!");
        }
    }

    public void searchBooks(String keyword) {
        for (Book book : books.values()) {
            if (book.getTitle().toLowerCase().contains(keyword.toLowerCase()) ||
                book.getAuthor().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(book);
            }
        }
    }

    public void displayAllBooks() {
        books.values().forEach(System.out::println);
    }
}
