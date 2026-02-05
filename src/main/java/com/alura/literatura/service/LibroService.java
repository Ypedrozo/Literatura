package com.alura.literalura.service;

import com.alura.literalura.dto.*;
import com.alura.literalura.model.*;
import com.alura.literalura.repository.*;
import org.springframework.stereotype.Service;

import java.util.Scanner;

@Service
public class LibroService {

    private final GutendexService api;
    private final LibroRepository libroRepo;
    private final AutorRepository autorRepo;

    public LibroService(GutendexService api, LibroRepository libroRepo, AutorRepository autorRepo) {
        this.api = api;
        this.libroRepo = libroRepo;
        this.autorRepo = autorRepo;
    }

    public void buscarLibroPorTitulo(Scanner scanner) {
        System.out.print("Ingrese el título: ");
        String titulo = scanner.nextLine();

        if (libroRepo.findByTituloIgnoreCase(titulo).isPresent()) {
            System.out.println("❌ El libro ya está registrado.");
            return;
        }

        var respuesta = api.buscarLibro(titulo);

        if (respuesta.resultados().isEmpty()) {
            System.out.println("❌ Libro no encontrado.");
            return;
        }

        var datos = respuesta.resultados().get(0);
        var autorDatos = datos.autores().get(0);

        Autor autor = autorRepo.save(
                new Autor(autorDatos.nombre(), autorDatos.nacimiento(), autorDatos.fallecimiento())
        );

        Libro libro = new Libro(datos.titulo(), datos.idioma().get(0), datos.descargas(), autor);
        libroRepo.save(libro);

        System.out.println("✅ Libro registrado correctamente");
        System.out.println(libro);
    }

    public void listarLibros() {
        libroRepo.findAll().forEach(System.out::println);
    }

    public void listarAutores() {
        autorRepo.findAll().forEach(a -> System.out.println(a.getNombre()));
    }

    public void autoresVivos(Scanner scanner) {
        System.out.print("Ingrese el año: ");
        int anio = scanner.nextInt();
        autorRepo.findByNacimientoLessThanEqualAndFallecimientoGreaterThanEqual(anio, anio)
                .forEach(a -> System.out.println(a.getNombre()));
    }

    public void listarPorIdioma(Scanner scanner) {
        System.out.print("Idioma (ES, EN, FR, PT): ");
        String idioma = scanner.nextLine();
        libroRepo.findByIdiomaIgnoreCase(idioma).forEach(System.out::println);
    }
}
