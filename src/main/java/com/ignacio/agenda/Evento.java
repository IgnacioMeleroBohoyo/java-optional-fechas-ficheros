package com.ignacio.agenda;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import java.util.Objects;

/**
 * Un evento de la agenda. Es un record: datos inmutables con
 * equals/hashCode/toString generados por el compilador.
 */
public record Evento(String titulo, LocalDate fecha, Categoria categoria, String lugar) {

    private static final DateTimeFormatter FORMATO =
            DateTimeFormatter.ofPattern("EEEE d 'de' MMMM 'de' yyyy", Locale.of("es", "ES"));

    public Evento {
        Objects.requireNonNull(titulo, "El título es obligatorio");
        Objects.requireNonNull(fecha, "La fecha es obligatoria");
        Objects.requireNonNull(categoria, "La categoría es obligatoria");
        if (titulo.isBlank()) {
            throw new IllegalArgumentException("El título no puede estar vacío");
        }
        lugar = (lugar == null) ? "" : lugar.trim();
    }

    /** Días que faltan desde hoy; negativo si el evento ya pasó. */
    public long diasHasta(LocalDate desde) {
        return ChronoUnit.DAYS.between(desde, fecha);
    }

    public String fechaBonita() {
        return fecha.format(FORMATO);
    }

    /** Línea CSV sencilla: titulo;fecha;categoria;lugar */
    String aCsv() {
        return String.join(";", titulo, fecha.toString(), categoria.name(), lugar);
    }

    static Evento desdeCsv(String linea) {
        String[] partes = linea.split(";", -1);
        if (partes.length != 4) {
            throw new IllegalArgumentException("Línea CSV no válida: " + linea);
        }
        return new Evento(partes[0], LocalDate.parse(partes[1]),
                Categoria.valueOf(partes[2]), partes[3]);
    }
}
