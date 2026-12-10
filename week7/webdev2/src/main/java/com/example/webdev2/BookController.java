package com.example.webdev2;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {

private final List<Book> books = new ArrayList<>();
private long nextId = 5;

public BookController() {
books.add(new Book(1L, "The Great Gatsby", "F. Scott Fitzgerald", 1925));
books.add(new Book(2L, "1984", "George Orwell", 1949));
books.add(new Book(3L, "To Kill a Mockingbird", "Harper Lee", 1960));
books.add(new Book(4L, "The Hobbit", "J.R.R. Tolkien", 1937));
}

@GetMapping
public String getBooks(@RequestParam(required = false) String author, Model model) {
List<Book> filteredBooks;
if (author == null || author.isBlank()) {
filteredBooks = books;
} else {
filteredBooks = books.stream()
.filter(book -> book.getAuthor().equalsIgnoreCase(author))
.toList();
}
model.addAttribute("books", filteredBooks);
model.addAttribute("author", author);
return "books";
}

@GetMapping("/{id}")
public String getBook(@PathVariable Long id, Model model) {
Book book = books.stream()
.filter(b -> b.getId().equals(id))
.findFirst()
.orElse(null);
if (book == null) {
return "redirect:/books";
}
model.addAttribute("book", book);
return "book-detail";
}

@GetMapping("/new")
public String showCreateForm(Model model) {
model.addAttribute("book", new Book());
return "book-form";
}

@PostMapping
public String createBook(@Valid @ModelAttribute("book") Book book, BindingResult result) {
if (result.hasErrors()) {
return "book-form";
}
book.setId(nextId++);
books.add(book);
return "redirect:/books";
}

@GetMapping("/{id}/edit")
public String showEditForm(@PathVariable Long id, Model model) {
Book book = books.stream()
.filter(b -> b.getId().equals(id))
.findFirst()
.orElse(null);
if (book == null) {
return "redirect:/books";
}
model.addAttribute("book", book);
return "book-form";
}

@PostMapping("/{id}")
public String updateBook(@PathVariable Long id, @Valid @ModelAttribute("book") Book updatedBook, BindingResult result) {
if (result.hasErrors()) {
return "book-form";
}
for (int i = 0; i < books.size(); i++) {
if (books.get(i).getId().equals(id)) {
updatedBook.setId(id);
books.set(i, updatedBook);
break;
}
}
return "redirect:/books";
}

@PostMapping("/{id}/delete")
public String deleteBook(@PathVariable Long id) {
books.removeIf(b -> b.getId().equals(id));
return "redirect:/books";
}
}
