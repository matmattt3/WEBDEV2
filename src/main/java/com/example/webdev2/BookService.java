package com.example.webdev2;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookService {

private final BookRepository bookRepository;

public BookService(BookRepository bookRepository) {
this.bookRepository = bookRepository;
}

public List<Book> getAllBooks(String author) {
if (author != null && !author.isEmpty()) {
return bookRepository.findByAuthor(author);
}
return bookRepository.findAll();
}

public Book getBookById(Long id) {
return bookRepository.findById(id);
}

public Book saveBook(Book book) {
return bookRepository.save(book);
}

public void deleteBook(Long id) {
bookRepository.deleteById(id);
}
}
