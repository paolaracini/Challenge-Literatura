package com.pao.literalura.model;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private Integer apiId;

    @Column(nullable = false)
    private String title;

    private String language;
    private Integer downloads;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "author_id")
    private Author author;

    public Book() {
    }

    public Book(Integer apiId, String title, String language, Integer downloads) {
        this.apiId = apiId;
        this.title = title;
        this.language = language;
        this.downloads = downloads;
    }

    public Long getId() {
        return id;
    }

    public Integer getApiId() {
        return apiId;
    }

    public String getTitle() {
        return title;
    }

    public String getLanguage() {
        return language;
    }

    public Integer getDownloads() {
        return downloads;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book book)) return false;
        return Objects.equals(apiId, book.apiId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(apiId);
    }

    @Override
    public String toString() {
        return "Libro: " + title +
                " | Autor: " + (author != null ? author.getName() : "Desconocido") +
                " | Idioma: " + (language != null ? language : "N/D") +
                " | Descargas: " + (downloads != null ? downloads : 0);
    }
}
