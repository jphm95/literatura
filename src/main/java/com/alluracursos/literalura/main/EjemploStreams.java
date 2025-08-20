package com.alluracursos.literalura.main;

import java.util.Arrays;
import java.util.List;

public class EjemploStreams {
    public void muestraEjemplo() {
        List<String> nombres = Arrays.asList("JP", "María", "Ludwig", "Nikolai");

        nombres.stream()
                .sorted()
                .limit(3)
                .filter(n -> n.startsWith("L"))
                .map(n -> n.toUpperCase())
                .forEach(System.out::println);
    }
}
