package com.alura.literalura.principal;

import com.alura.literalura.service.LibroService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class Principal {

    private final LibroService libroService;
    private final Scanner scanner = new Scanner(System.in);

    public Principal(LibroService libroService) {
        this.libroService = libroService;
        ejecutarMenu();
    }

    public void ejecutarMenu() {
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("""
                \n===== LITERALURA =====
                1 - Buscar libro por título
                2 - Listar libros registrados
                3 - Listar autores registrados
                4 - Autores vivos en un año
                5 - Listar libros por idioma
                0 - Salir
                """);

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1 -> libroService.buscarLibroPorTitulo(scanner);
                case 2 -> libroService.listarLibros();
                case 3 -> libroService.listarAutores();
                case 4 -> libroService.autoresVivos(scanner);
                case 5 -> libroService.listarPorIdioma(scanner);
                case 0 -> System.out.println("👋 Hasta luego");
                default -> System.out.println("❌ Opción inválida");
            }
        }
    }
}
