package day09.library;

import java.util.ArrayList;
import java.util.List;

public class Library {
    private final List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void issueBook(String title) throws BookAlreadyIssuedException {
        Book book = findByTitle(title);
        if (book.isIssued()) {
            throw new BookAlreadyIssuedException(title);
        }
        book.setIssued(true);
    }

    public void returnBook(String title) {
        findByTitle(title).setIssued(false);
    }

    public List<Book> getBooks() {
        return books;
    }

    private Book findByTitle(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                return b;
            }
        }
        throw new IllegalArgumentException("Книга не найдена: " + title);
    }
}
