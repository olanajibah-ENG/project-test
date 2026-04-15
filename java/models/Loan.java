package models;

public class Loan {
    private Book book;       // ← Association مع Book
    private Member member;   // ← Association مع Member
    private boolean returned;

    public Loan(Book book, Member member) {
        this.book = book;
        this.member = member;
        this.returned = false;
    }

    public Book getBook() { return book; }
    public Member getMember() { return member; }
    public boolean isReturned() { return returned; }
    public void returnBook() { this.returned = true; }
}
