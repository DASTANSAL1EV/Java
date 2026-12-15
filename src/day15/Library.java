package day15;

import day06.Reader;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Library {
    private final List<Book> books = new ArrayList<>();
    private final Map<Integer, Reader> readers = new HashMap<>();
    private final Set<Book> issuedBooks = new HashSet<>();

    public void addBook(Book book)        { books.add(book); }
    public void addReader(Reader reader)  { readers.put(reader.getTicketNumber(), reader); }
}
