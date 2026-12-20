package lab7;

import java.util.List;

public class LibraryData {

    private final List<Book> books;
    private final List<Visitor> visitors;

    public LibraryData(List<Book> books, List<Visitor> visitors) {
        this.books = books;
        this.visitors = visitors;
    }

    public List<Book> getBooks() {
        return books;
    }

    public List<Visitor> getVisitors() {
        return visitors;
    }
}