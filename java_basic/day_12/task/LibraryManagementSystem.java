import java.util.*;

class Book {

    private int bookId;

    private String title, author;

    private boolean available = true;

    public Book(int bookId, String title, String author) {

        this.bookId = bookId;

        this.title = title;

        this.author = author;

    }

    public int getBookId() { return bookId; }

    public String getTitle() { return title; }

    public String getAuthor() { return author; }

    public boolean isAvailable() { return available; }

    public void setAvailable(boolean available) { this.available = available; }

    public void displayInfo() {

        System.out.println("ID: " + bookId + " | Title: " + title + " | Author: " + author + " | Status: " + (available ? "Available" : "Issued"));

    }

}

class Member {

    private int memberId;

    private String name;

    private List<Book> borrowedBooks = new ArrayList<>();

    public Member(int memberId, String name) {

        this.memberId = memberId;

        this.name = name;

    }

    public int getMemberId() { return memberId; }

    public String getName() { return name; }

    public List<Book> getBorrowedBooks() { return borrowedBooks; }

    public void borrowBook(Library library, int bookId) { library.issueBook(this, bookId); }

    public void returnBook(Library library, int bookId) { library.returnBook(this, bookId); }

}

class Library {

    private List<Book> books = new ArrayList<>();

    public void addBook(Book book) { books.add(book); }

    private Book findBook(int bookId) {

        for (Book b : books) {

            if (b.getBookId() == bookId) return b;

        }

        return null;

    }

    public void issueBook(Member member, int bookId) {

        Book book = findBook(bookId);

        if (book == null) {

            System.out.println("Book ID " + bookId + " not found.");

        } else if (!book.isAvailable()) {

            System.out.println("Cannot issue '" + book.getTitle() + "' to " + member.getName() + " - Already issued.");

        } else {

            book.setAvailable(false);

            member.getBorrowedBooks().add(book);

            System.out.println("Book '" + book.getTitle() + "' issued to " + member.getName() + ".");

        }

    }

    public void returnBook(Member member, int bookId) {

        Book book = findBook(bookId);

        if (book != null && member.getBorrowedBooks().remove(book)) {

            book.setAvailable(true);

            System.out.println("Book '" + book.getTitle() + "' returned by " + member.getName() + ".");

        } else {

            System.out.println("Invalid return request for Book ID " + bookId + ".");

        }

    }

    public void displayBooks() {

        System.out.println("--- Library Catalog ---");

        for (Book b : books) b.displayInfo();

    }

}

public class LibraryManagementSystem {

    public static void main(String[] args) {

        Library library = new Library();

        library.addBook(new Book(101, "Clean Code", "Robert C. Martin"));

        library.addBook(new Book(102, "Effective Java", "Joshua Bloch"));

        Member m1 = new Member(1, "Dinesh");

        Member m2 = new Member(2, "Arjun");

        library.displayBooks();

        m1.borrowBook(library, 101);

        m2.borrowBook(library, 101);

        library.displayBooks();

        m1.returnBook(library, 101);

        m2.borrowBook(library, 101);

        library.displayBooks();

    }

}

