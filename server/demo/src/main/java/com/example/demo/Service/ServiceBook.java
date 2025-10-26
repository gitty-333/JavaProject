package com.example.demo.Service;

import com.example.demo.Dto.BookDto;
import com.example.demo.Entity.Book;
import com.example.demo.Repository.RepositoryBooks;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ServiceBook implements Ibook {
    RepositoryBooks Rep;

    @Autowired
    public ServiceBook(RepositoryBooks rp) {
        Rep = rp;
    }

    public BookDto mapper(Book book) {
        return new BookDto(book.getBookId(), book.getAuthor(), book.getBookName(), book.getReleaseDate());
    }

    public Book mapper(BookDto book) {
        return new Book(book.getAuthor(), book.getBookName(), book.getReleaseDate(), null);
    }

    @Override
    public BookDto GetByCode(Integer code) {
        Book book = Rep.findById(code).orElse(null);
        if (book != null)
            return mapper(book);
        return null;
    }

    @Override
    public Boolean UpdateBook(Integer IdBook, BookDto newBook) {
        Book book = Rep.findById(IdBook).orElse(null);
        if (book == null) return false;

        book.setBookName(newBook.getBookName());
        book.setAuthor(newBook.getAuthor());
        book.setReleaseDate(newBook.getReleaseDate());

        Rep.save(book);
        return true;
    }

    @Override
    public Boolean AddBook(BookDto book) {
        Rep.save(mapper(book));
        return true;
    }

    @Override
    public List<BookDto> GetAllBooks() {
        List<Book> l = (List<Book>) Rep.findAll();
        List<BookDto> list = new ArrayList<>();
        l.forEach(x -> list.add(mapper(x)));
        return list;
    }

    @Override
    public BookDto GetBooksByName(String name) {
        List<Book> books = (List<Book>) Rep.findAll();
        Book b1 = books.stream().filter(b -> b.getBookName().equals(name)).findFirst().orElse(null);
        return b1 != null ? mapper(b1) : null;
    }

    @Override
    public List<BookDto> GetBooksByPublicationDate(int year) {
        List<Book> l = (List<Book>) Rep.findAll();
        return l.stream()
                .filter(x -> x.getReleaseDate().getYear() == year)
                .map(this::mapper)
                .toList();
    }
}
