package day10;

public class BookAlreadyIssuedException extends Exception{
    public BookAlreadyIssuedException(String title) {
        super("Книга уже выдана" + title);
    }
}
