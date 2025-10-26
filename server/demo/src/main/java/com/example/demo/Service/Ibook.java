package com.example.demo.Service;

import com.example.demo.Dto.BookDto;
import java.util.List;

public interface Ibook {
    BookDto GetByCode(Integer code);
    Boolean UpdateBook(Integer IdBook, BookDto newBook); // 👈 שינוי כאן
    Boolean AddBook(BookDto book);
    List<BookDto> GetAllBooks();
    BookDto GetBooksByName(String name);
    List<BookDto> GetBooksByPublicationDate(int year);
}
