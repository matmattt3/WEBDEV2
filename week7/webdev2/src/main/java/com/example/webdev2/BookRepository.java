package com.example.webdev2;

import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class BookRepository {

private final List<Book> books = new ArrayList<>();
private long nextId = 5L;

public BookRepository() {
books.add(new Book(1L, "The Great Gatsby", "F. Scott Fitzgerald", 1925));
books.add(new Book(2L, "1984", "George Orwell", 1949));
books.add(new Book(3L, "To Kill a Mockingbird", "Harper Lee", 1960));
books.add(new Book(4L, "The Hobbit", "J.R.R. Tolkien", 1937));
}

public List<Book> findAll() {
return books;
}

public List<Book> findByAuthor(String author) {
return books.stream()
.filter(book -> book.getAuthor().equalsIgnoreCase(author))
.toList();
}

public Book findById(Long id) {
return books.stream()
.filter(b -> b.getId().equals(id))
.findFirst()
.orElse(null);
}

public Book save(Book book) {
if (book.getId() == null) {
book.setId(nextId++);
books.add(book);
} else {
Book existing = findById(book.getId());
if (existing != null) {
existing.setTitle(book.getTitle());
existing.setAuthor(book.getAuthor());
existing.setPublicationYear(book.getPublicationYear());
}
}
return book;
}

public void deleteById(Long id) {
books.removeIf(b -> b.getId().equals(id));
}
}
