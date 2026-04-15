package services;

import models.Book;
import models.Member;
import models.Loan;
import java.util.ArrayList;
import java.util.List;

public class LoanService {
    private List<Loan> loans;           // ← Aggregation مع Loan
    private BookService bookService;    // ← Association مع BookService

    public LoanService(BookService bookService) {
        this.loans = new ArrayList<>();
        this.bookService = bookService;
    }

    public Loan borrowBook(Member member, Book book) {
        if (!book.isAvailable()) return null;
        book.setAvailable(false);
        Loan loan = new Loan(book, member);
        loans.add(loan);
        return loan;
    }

    public void returnBook(Loan loan) {
        loan.returnBook();
        loan.getBook().setAvailable(true);
    }

    public List<Loan> getActiveLoans() {
        List<Loan> active = new ArrayList<>();
        for (Loan loan : loans) {
            if (!loan.isReturned()) active.add(loan);
        }
        return active;
    }
}
