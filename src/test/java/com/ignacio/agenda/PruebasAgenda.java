package com.ignacio.agenda;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;

/**
 * Comprobaciones sencillas sin framework, para ejecutar a mano.
 * El siguiente paso en mi ruta es pasarlas a JUnit 5.
 */
public class PruebasAgenda {

    public static void main(String[] args) throws IOException {
        LocalDate hoy = LocalDate.of(2026, 12, 18);
        Agenda agenda = new Agenda();
        agenda.anadir(new Evento("Examen", hoy.plusDays(5), Categoria.EXAMEN, "Instituto"));
        agenda.anadir(new Evento("Entrega", hoy.plusDays(2), Categoria.ENTREGA, ""));
        agenda.anadir(new Evento("Pasado", hoy.minusDays(1), Categoria.PERSONAL, ""));

        comprobar(agenda.buscarPorTitulo("examen").isPresent(), "buscar existente");
        comprobar(agenda.buscarPorTitulo("no existe").isEmpty(), "buscar inexistente");
        comprobar(agenda.siguienteEvento(hoy)
                .map(Evento::titulo).orElse("").equals("Entrega"), "siguiente evento");
        comprobar(agenda.proximos(hoy, 7).size() == 2, "próximos 7 días");
        comprobar(agenda.proximos(hoy, 7).get(0).titulo().equals("Entrega"),
                "orden por fecha");
        comprobar(new Evento("X", hoy.plusDays(3), Categoria.CLASE, "")
                .diasHasta(hoy) == 3, "días hasta el evento");

        Path temporal = Files.createTempFile("agenda", ".csv");
        try {
            agenda.guardar(temporal);
            Agenda cargada = Agenda.cargar(temporal);
            comprobar(cargada.todos().equals(agenda.todos()), "guardar y cargar CSV");
        } finally {
            Files.deleteIfExists(temporal);
        }

        System.out.println("Todas las pruebas han pasado.");
    }

    private static void comprobar(boolean condicion, String nombre) {
        if (!condicion) {
            throw new AssertionError("Falla la prueba: " + nombre);
        }
        System.out.println("OK - " + nombre);
    }
}
