package services;

import models.Book;
import java.util.ArrayList;
import java.util.List;

public class BookService {
    private List<Book> books;   // ← Aggregation مع Book

    public BookService() {
        this.books = new ArrayList<>();
    }

    public void addBook(Book book) { books.add(book); }

    public Book findByIsbn(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) return book;
        }
        return null;
    }

    public List<Book> getAvailableBooks() {
        List<Book> available = new ArrayList<>();
        for (Book book : books) {
            if (book.isAvailable()) available.add(book);
        }
        return available;
    }
}
