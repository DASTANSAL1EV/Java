package day15;

public class Library {
    private final List<Book> books = new ArrayList<>();
    private final Map<Integer, Reader> readers = new HashMap<>();
    private final Set<Book> issuedBooks = new HashSet<>();

    public void addBook(Book book)        { books.add(book); }
    public void addReader(Reader reader)  { readers.put(reader.getId(), reader); }
}
