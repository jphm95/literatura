package com.alluracursos.literalura.main;

import com.alluracursos.literalura.model.DatosLibro;
import com.alluracursos.literalura.model.Libro;
import com.alluracursos.literalura.model.RespuestaLibros;
import com.alluracursos.literalura.service.ConsumoAPI;
import com.alluracursos.literalura.service.ConvierteDatos;

import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class PrincipalLibros {
    private static final String URL_BASE = "https://gutendex.com/books/";
    private final Scanner teclado = new Scanner(System.in);
    private final ConsumoAPI api = new ConsumoAPI();
    private final ConvierteDatos conv = new ConvierteDatos();

    public void menu() {
        var opcion = -1;
        while (opcion != 5) {
            System.out.println("""
                    1 - Buscar libros por título
                    2 - Top 10 por descargas (primera página)
                    3 - Listar por idioma (código ISO, ej: es, en, pt)
                    4 - Autores de una búsqueda
                    5 - Salir
                    """);
            var linea = teclado.nextLine();
            if (linea.isBlank()) continue;
            try {
                opcion = Integer.parseInt(linea);
            } catch (Exception e) {
                opcion = -1;
            }
            switch (opcion) {
                case 1 -> buscarPorTitulo();
                case 2 -> topDescargasPrimeraPagina();
                case 3 -> listarPorIdioma();
                case 4 -> autoresDeBusqueda();
                case 5 -> System.out.println("Fin");
                default -> System.out.println("Opción inválida");
            }
        }
    }

    private void buscarPorTitulo() {
        System.out.println("Título a buscar:");
        var q = teclado.nextLine();
        var r = consultar(URL_BASE + "?search=" + q.replace(" ", "+"));
        var libros = mapear(r);
        imprimirLista(libros);
    }

    private void topDescargasPrimeraPagina() {
        var r = consultar(URL_BASE);
        var libros = mapear(r).stream()
                .sorted(Comparator.comparing(Libro::getDescargas).reversed())
                .limit(10)
                .collect(Collectors.toList());
        imprimirLista(libros);
    }

    private void listarPorIdioma() {
        System.out.println("Código de idioma:");
        var lang = teclado.nextLine().trim();
        var r = consultar(URL_BASE + "?languages=" + lang);
        var libros = mapear(r);
        imprimirLista(libros);
    }

    private void autoresDeBusqueda() {
        System.out.println("Título a buscar:");
        var q = teclado.nextLine();
        var r = consultar(URL_BASE + "?search=" + q.replace(" ", "+"));
        var autores = mapear(r).stream()
                .flatMap(l -> l.getAutores().stream().map(a -> a.getNombre()))
                .distinct()
                .sorted()
                .toList();
        if (autores.isEmpty()) System.out.println("Sin resultados");
        else autores.forEach(System.out::println);
    }

    private RespuestaLibros consultar(String url) {
        var json = api.obtenerDatos(url);
        return conv.obtenerDatos(json, RespuestaLibros.class);
    }

    private List<Libro> mapear(RespuestaLibros r) {
        if (r == null || r.resultados() == null) return List.of();
        return r.resultados().stream().map(DatosLibro::new).map(Libro::new).collect(Collectors.toList());
    }

    private void imprimirLista(List<Libro> libros) {
        if (libros.isEmpty()) System.out.println("Sin resultados");
        else libros.forEach(System.out::println);
    }
}