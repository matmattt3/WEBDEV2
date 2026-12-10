package com.example.webdev2;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;

public class Book {
private Long id;

@NotBlank(message = "Title is required")
private String title;

@NotBlank(message = "Author is required")
private String author;

@Min(value = 1450, message = "Year must be 1450 or later")
@Max(value = 2026, message = "Year must not be in the future")
private int publicationYear;

public Book() {
}

public Book(Long id, String title, String author, int publicationYear) {
this.id = id;
this.title = title;
this.author = author;
this.publicationYear = publicationYear;
}

public Long getId() {
return id;
}

public void setId(Long id) {
this.id = id;
}

public String getTitle() {
return title;
}

public void setTitle(String title) {
this.title = title;
}

public String getAuthor() {
return author;
}

public void setAuthor(String author) {
this.author = author;
}

public int getPublicationYear() {
return publicationYear;
}

public void setPublicationYear(int publicationYear) {
this.publicationYear = publicationYear;
}
}
