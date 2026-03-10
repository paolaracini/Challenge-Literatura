package com.pao.literalura.principal;

import com.pao.literalura.model.Author;
import com.pao.literalura.model.Book;
import com.pao.literalura.service.LiteraluraService;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class Principal {

    private final LiteraluraService service;
    private final Scanner teclado = new Scanner(System.in);

    public Principal(LiteraluraService service) {
        this.service = service;
    }

    public void mostrarMenu() {
        int opcion = -1;
        while (opcion != 0) {
            System.out.println("""
                    \n***** LITERALURA *****
                    1 - Buscar libro por título
                    2 - Listar libros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos en un determinado año
                    5 - Listar libros por idioma
                    0 - Salir
                    """);
            System.out.print("Elige una opción: ");

            if (!teclado.hasNextInt()) {
                System.out.println("Debes ingresar un número válido.");
                teclado.nextLine();
                continue;
            }

            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {
                case 1 -> buscarLibroPorTitulo();
                case 2 -> listarLibrosRegistrados();
                case 3 -> listarAutoresRegistrados();
                case 4 -> listarAutoresVivosEnAnio();
                case 5 -> listarLibrosPorIdioma();
                case 0 -> System.out.println("Cerrando LiterAlura...");
                default -> System.out.println("Opción no válida.");
            }
        }
    }

    private void buscarLibroPorTitulo() {
        System.out.print("Escribe el título del libro: ");
        String titulo = teclado.nextLine();
        service.buscarYGuardarLibro(titulo)
                .ifPresentOrElse(
                        libro -> System.out.println("\nLibro encontrado y guardado:\n" + libro),
                        () -> System.out.println("No se encontró ningún libro con ese criterio.")
                );
    }

    private void listarLibrosRegistrados() {
        List<Book> libros = service.listarLibrosRegistrados();
        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados todavía.");
            return;
        }
        libros.forEach(System.out::println);
    }

    private void listarAutoresRegistrados() {
        List<Author> autores = service.listarAutoresRegistrados();
        if (autores.isEmpty()) {
            System.out.println("No hay autores registrados todavía.");
            return;
        }
        autores.forEach(System.out::println);
    }

    private void listarAutoresVivosEnAnio() {
        System.out.print("Ingresa el año: ");
        if (!teclado.hasNextInt()) {
            System.out.println("El año debe ser numérico.");
            teclado.nextLine();
            return;
        }
        int anio = teclado.nextInt();
        teclado.nextLine();
        List<Author> autores = service.listarAutoresVivosEnAnio(anio);
        if (autores.isEmpty()) {
            System.out.println("No se encontraron autores vivos en ese año.");
            return;
        }
        autores.forEach(System.out::println);
    }

    private void listarLibrosPorIdioma() {
        System.out.println("Idiomas sugeridos: en, es, fr, pt");
        System.out.print("Ingresa el código del idioma: ");
        String idioma = teclado.nextLine();
        List<Book> libros = service.listarLibrosPorIdioma(idioma);
        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados para ese idioma.");
            return;
        }
        libros.forEach(System.out::println);
    }
}
