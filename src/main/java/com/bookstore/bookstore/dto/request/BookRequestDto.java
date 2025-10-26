package com.bookstore.bookstore.dto.request;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class BookRequestDto {

    @NotBlank(message = "Title cannot be blank")
    @Size(min = 2, max = 100)
    private String title;

    @NotBlank(message = "Author is required")
    @Size(min = 2, max = 50)
    private String author;

    @Positive(message = "Price must be greater than 0")
    private double price;

    @NotBlank(message = "ISBN is required")
    @Pattern(regexp = "^[0-9]{13}$")
    private String isbn;

    @PastOrPresent(message = "Published date cannot be in the future")
    private LocalDate publishedDate;

    // --- Getters & Setters ---
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public LocalDate getPublishedDate() { return publishedDate; }
    public void setPublishedDate(LocalDate publishedDate) { this.publishedDate = publishedDate; }
}
