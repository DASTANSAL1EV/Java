package day09.library;

public class Book {
    private final String title;
    private final String author;
    private boolean issued;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public String getTitle()  { return title; }
    public String getAuthor() { return author; }
    public boolean isIssued() { return issued; }
    public void setIssued(boolean issued) { this.issued = issued; }

    @Override
    public String toString() {
        return title + " (" + author + ")" + (issued ? " [выдана]" : " [в наличии]");
    }
}
