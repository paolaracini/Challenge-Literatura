package com.pao.literalura.repository;

import com.pao.literalura.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {
    Optional<Book> findByApiId(Integer apiId);
    Optional<Book> findByTitleIgnoreCase(String title);
    List<Book> findByLanguageIgnoreCase(String language);
}
