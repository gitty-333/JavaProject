package com.example.demo.Entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "book")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int bookId;

    @Column(length = 9)
    private String author;

    private String bookName;

    private LocalDate releaseDate;

    @OneToMany(mappedBy = "book")
    private List<Lending> lendings;

    // ===== קונסטרקטור ריק ל-JPA =====
    public Book() {}

    // ===== קונסטרקטור מלא =====
    public Book(String author, String bookName, LocalDate releaseDate, List<Lending> lendings) {
        this.author = author;
        this.bookName = bookName;
        this.releaseDate = releaseDate;
        this.lendings = lendings;
    }

    // ===== Getters =====
    public int getBookId() {
        return bookId;
    }

    public String getAuthor() {
        return author;
    }

    public String getBookName() {
        return bookName;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public List<Lending> getLendings() {
        return lendings;
    }

    // ===== Setters =====
    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public void setLendings(List<Lending> lendings) {
        this.lendings = lendings;
    }
}
