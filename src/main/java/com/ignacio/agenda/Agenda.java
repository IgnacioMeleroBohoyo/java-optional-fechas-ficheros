package com.ignacio.agenda;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * Agenda de eventos en memoria, con guardado y carga en un fichero CSV
 * usando java.nio.file. Las búsquedas devuelven Optional en vez de null.
 */
public class Agenda {

    private final List<Evento> eventos = new ArrayList<>();

    public void anadir(Evento evento) {
        eventos.add(evento);
    }

    public List<Evento> todos() {
        return List.copyOf(eventos);
    }

    /** Busca por título (sin distinguir mayúsculas). Vacío si no existe. */
    public Optional<Evento> buscarPorTitulo(String titulo) {
        return eventos.stream()
                .filter(e -> e.titulo().equalsIgnoreCase(titulo.trim()))
                .findFirst();
    }

    /** El evento más cercano a partir de una fecha, si hay alguno. */
    public Optional<Evento> siguienteEvento(LocalDate desde) {
        return eventos.stream()
                .filter(e -> !e.fecha().isBefore(desde))
                .min(Comparator.comparing(Evento::fecha));
    }

    /** Eventos entre hoy y los próximos {@code dias} días, ordenados por fecha. */
    public List<Evento> proximos(LocalDate desde, int dias) {
        LocalDate limite = desde.plusDays(dias);
        return eventos.stream()
                .filter(e -> !e.fecha().isBefore(desde) && !e.fecha().isAfter(limite))
                .sorted(Comparator.comparing(Evento::fecha))
                .toList();
    }

    public List<Evento> porCategoria(Categoria categoria) {
        return eventos.stream()
                .filter(e -> e.categoria() == categoria)
                .sorted(Comparator.comparing(Evento::fecha))
                .toList();
    }

    /** Guarda la agenda en CSV con NIO (crea o sobrescribe el fichero). */
    public void guardar(Path ruta) throws IOException {
        List<String> lineas = eventos.stream().map(Evento::aCsv).toList();
        Files.write(ruta, lineas, StandardCharsets.UTF_8);
    }

    /** Carga una agenda desde CSV. Si el fichero no existe, devuelve una vacía. */
    public static Agenda cargar(Path ruta) throws IOException {
        Agenda agenda = new Agenda();
        if (Files.notExists(ruta)) {
            return agenda;
        }
        for (String linea : Files.readAllLines(ruta, StandardCharsets.UTF_8)) {
            if (!linea.isBlank()) {
                agenda.anadir(Evento.desdeCsv(linea.trim()));
            }
        }
        return agenda;
    }
}
