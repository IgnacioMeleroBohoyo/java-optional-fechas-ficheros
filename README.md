# Java moderno: Optional, fechas y ficheros

Proyecto de práctica de DAM: una agenda de eventos de estudiante
(exámenes, entregas, clases) para dar el siguiente paso en Java moderno
después de streams y records.

## Qué practica

- **`Optional`** en las búsquedas, en vez de devolver `null`:
  `buscarPorTitulo` y `siguienteEvento` obligan a tratar el caso
  «no existe» con `map`, `orElse` o `ifPresentOrElse`.
- **`java.time`**: `LocalDate`, suma de días con `plusDays`,
  diferencia con `ChronoUnit.DAYS` y formato en español con
  `DateTimeFormatter` («viernes 18 de diciembre de 2026»).
- **Ficheros con NIO** (`java.nio.file.Files` y `Path`): guardar y
  cargar la agenda en CSV con UTF-8.
- **Enums** para la categoría del evento, en vez de textos libres.
- **Records** inmutables con validación en el constructor compacto.
- Streams para filtrar y ordenar los próximos eventos.

## Estructura

```text
src/main/java/com/ignacio/agenda/
├── Categoria.java   enum con los tipos de evento
├── Evento.java      record con fecha, días restantes y CSV
├── Agenda.java      búsquedas con Optional y guardado/carga NIO
└── Main.java        demostración por consola
src/test/java/com/ignacio/agenda/
└── PruebasAgenda.java   comprobaciones ejecutables sin framework
```

## Cómo ejecutarlo

Requiere Java 17 o superior, sin dependencias:

```bash
javac -d out $(find src/main/java -name "*.java")
java -cp out com.ignacio.agenda.Main

# Pruebas
javac -cp out -d out src/test/java/com/ignacio/agenda/PruebasAgenda.java
java -cp out com.ignacio.agenda.PruebasAgenda
```

## Salida de ejemplo

```text
Próximos 7 días:
- Clase de interfaces (sábado 19 de diciembre de 2026, faltan 1 días)
- Entrega práctica Spring Boot (domingo 20 de diciembre de 2026, faltan 2 días)
- Examen de acceso a datos (miércoles 23 de diciembre de 2026, faltan 5 días)

Siguiente evento: Clase de interfaces
Buscar algo que no existe: (sin resultados)
```

## Tecnologías

Java 17/21 · Optional · java.time · NIO · records · enums
