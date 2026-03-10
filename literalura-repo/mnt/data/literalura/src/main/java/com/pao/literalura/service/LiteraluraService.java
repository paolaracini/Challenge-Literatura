package com.pao.literalura.service;

import com.pao.literalura.client.GutendexClient;
import com.pao.literalura.dto.GutendexAuthorDTO;
import com.pao.literalura.dto.GutendexBookDTO;
import com.pao.literalura.dto.GutendexResponseDTO;
import com.pao.literalura.model.Author;
import com.pao.literalura.model.Book;
import com.pao.literalura.repository.AuthorRepository;
import com.pao.literalura.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class LiteraluraService {

    private final GutendexClient gutendexClient;
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public LiteraluraService(GutendexClient gutendexClient,
                             BookRepository bookRepository,
                             AuthorRepository authorRepository) {
        this.gutendexClient = gutendexClient;
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    @Transactional
    public Optional<Book> buscarYGuardarLibro(String titulo) {
        GutendexResponseDTO response = gutendexClient.buscarLibrosPorTitulo(titulo);
        if (response == null || response.results() == null || response.results().isEmpty()) {
            return Optional.empty();
        }

        GutendexBookDTO dto = response.results().stream()
                .max(Comparator.comparing(GutendexBookDTO::downloadCount,
                        Comparator.nullsLast(Integer::compareTo)))
                .orElse(null);

        if (dto == null || dto.id() == null) {
            return Optional.empty();
        }

        Optional<Book> existente = bookRepository.findByApiId(dto.id());
        if (existente.isPresent()) {
            return existente;
        }

        Book book = new Book(
                dto.id(),
                dto.title(),
                dto.languages() != null && !dto.languages().isEmpty() ? dto.languages().get(0) : null,
                dto.downloadCount()
        );

        Author author = crearOBuscarAutor(dto.authors());
        if (author != null) {
            author.addBook(book);
            authorRepository.save(author);
        } else {
            bookRepository.save(book);
        }

        return bookRepository.findByApiId(dto.id());
    }

    public List<Book> listarLibrosRegistrados() {
        return bookRepository.findAll();
    }

    public List<Author> listarAutoresRegistrados() {
        return authorRepository.findAll();
    }

    public List<Author> listarAutoresVivosEnAnio(int anio) {
        return authorRepository.findAll().stream()
                .filter(author -> author.estuvoVivoEn(anio))
                .toList();
    }

    public List<Book> listarLibrosPorIdioma(String idioma) {
        return bookRepository.findByLanguageIgnoreCase(idioma);
    }

    private Author crearOBuscarAutor(List<GutendexAuthorDTO> autores) {
        if (autores == null || autores.isEmpty()) {
            return null;
        }

        GutendexAuthorDTO primerAutor = autores.get(0);
        return authorRepository.findByNameIgnoreCase(primerAutor.name())
                .orElseGet(() -> authorRepository.save(new Author(
                        primerAutor.name(),
                        primerAutor.birthYear(),
                        primerAutor.deathYear()
                )));
    }
}
