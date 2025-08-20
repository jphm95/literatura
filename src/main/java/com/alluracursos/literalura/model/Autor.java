package com.alluracursos.literalura.model;

public class Autor {
    private final String nombre;
    private final Integer nacimiento;
    private final Integer fallecimiento;

    public Autor(DatosAutor d) {
        this.nombre = d.nombre();
        this.nacimiento = d.nacimiento();
        this.fallecimiento = d.fallecimiento();
    }

    public String getNombre() {
        return nombre;
    }

    public Integer getNacimiento() {
        return nacimiento;
    }

    public Integer getFallecimiento() {
        return fallecimiento;
    }

    @Override
    public String toString() {
        return String.format("%s (%s-%s)",
                nombre,
                nacimiento == null ? "" : nacimiento,
                fallecimiento == null ? "" : fallecimiento);
    }
}