package com.example.books.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String title;
    private String author;
    @Column(name = "publication_year")
    private Integer publicationYear;
    private String description;
    
    // Конструкторы
    public Book() {}
    
    public Book(String title, String author, Integer publicationYear, String description) {
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
        this.description = description;
    }
    
    // Геттеры и сеттеры (добавьте для всех полей!)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    
    public Integer getPublicationYear() { return publicationYear; }
    public void setPublicationYear(Integer publicationYear) { this.publicationYear = publicationYear; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}