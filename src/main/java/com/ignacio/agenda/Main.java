package com.ignacio.agenda;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;

/**
 * Demostración: agenda de un estudiante de DAM con Optional,
 * java.time (LocalDate) y ficheros con NIO.
 */
public class Main {

    public static void main(String[] args) throws IOException {
        LocalDate hoy = LocalDate.now();
        Agenda agenda = new Agenda();
        agenda.anadir(new Evento("Examen de acceso a datos", hoy.plusDays(5),
                Categoria.EXAMEN, "IES Valle Inclán"));
        agenda.anadir(new Evento("Entrega práctica Spring Boot", hoy.plusDays(2),
                Categoria.ENTREGA, "Aula virtual"));
        agenda.anadir(new Evento("Clase de interfaces", hoy.plusDays(1),
                Categoria.CLASE, "Aula 12"));
        agenda.anadir(new Evento("Cumpleaños de un amigo", hoy.plusDays(20),
                Categoria.PERSONAL, ""));

        System.out.println("Próximos 7 días:");
        for (Evento evento : agenda.proximos(hoy, 7)) {
            System.out.printf("- %s (%s, faltan %d días)%n",
                    evento.titulo(), evento.fechaBonita(), evento.diasHasta(hoy));
        }

        // Optional: tratar el caso "no existe" sin comprobar null.
        agenda.siguienteEvento(hoy).ifPresentOrElse(
                e -> System.out.println("\nSiguiente evento: " + e.titulo()),
                () -> System.out.println("\nNo hay eventos próximos."));

        agenda.buscarPorTitulo("examen de acceso a datos")
                .map(e -> "Encontrado: " + e.titulo() + " el " + e.fechaBonita())
                .ifPresent(System.out::println);

        System.out.println("Buscar algo que no existe: "
                + agenda.buscarPorTitulo("Examen de historia")
                        .map(Evento::titulo)
                        .orElse("(sin resultados)"));

        // Guardar y volver a cargar con NIO.
        Path fichero = Path.of("agenda.csv");
        agenda.guardar(fichero);
        Agenda cargada = Agenda.cargar(fichero);
        System.out.println("\nGuardados y recargados " + cargada.todos().size()
                + " eventos desde " + fichero.toAbsolutePath());
    }
}
