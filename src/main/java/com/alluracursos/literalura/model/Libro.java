package com.alluracursos.literalura.model;

import java.util.List;
import java.util.stream.Collectors;

public class Libro {
    private final Integer id;
    private final String titulo;
    private final List<Autor> autores;
    private final List<String> idiomas;
    private final Integer descargas;

    public Libro(DatosLibro d) {
        this.id = d.id();
        this.titulo = d.titulo();
        this.autores = d.autores() == null ? List.of() : d.autores().stream().map(Autor::new).collect(Collectors.toList());
        this.idiomas = d.idiomas() == null ? List.of() : d.idiomas();
        this.descargas = d.descargas() == null ? 0 : d.descargas();
    }

    public Integer getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public List<Autor> getAutores() {
        return autores;
    }

    public List<String> getIdiomas() {
        return idiomas;
    }

    public Integer getDescargas() {
        return descargas;
    }

    @Override
    public String toString() {
        String autoresStr = autores.isEmpty() ? "Desconocido" : autores.stream().map(Autor::getNombre).collect(Collectors.joining(", "));
        String idiomasStr = idiomas.isEmpty() ? "-" : String.join(",", idiomas);
        return String.format("id=%d, titulo='%s', autores=[%s], idiomas=[%s], descargas=%d",
                id, titulo, autoresStr, idiomasStr, descargas);
    }
}