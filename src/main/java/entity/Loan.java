package entity;

import javax.persistence.*;
import java.time.LocalDate;

/**
 * Loan Entity - Ödünç Alma
 * SmartLibrary2 Kütüphane Sistemi
 */
@Entity
@Table(name = "loans")
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "borrow_date", nullable = false)
    private LocalDate borrowDate;

    @Column(name = "return_date")
    private LocalDate returnDate; // nullable - kitap iade edilmediğinde null

    // OneToOne relationship: Bir ödünç kaydı bir kitaba bağlı
    @OneToOne
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    // ManyToOne relationship: Birden fazla ödünç kaydı bir öğrenciye ait olabilir
    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    // Default Constructor
    public Loan() {
    }

    // Parameterized Constructor
    public Loan(LocalDate borrowDate, Book book, Student student) {
        this.borrowDate = borrowDate;
        this.book = book;
        this.student = student;
        this.returnDate = null;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(LocalDate borrowDate) {
        this.borrowDate = borrowDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    @Override
    public String toString() {
        return "Loan{" +
                "id=" + id +
                ", borrowDate=" + borrowDate +
                ", returnDate=" + returnDate +
                ", book=" + (book != null ? book.getTitle() : "null") +
                ", student=" + (student != null ? student.getName() : "null") +
                '}';
    }
}
