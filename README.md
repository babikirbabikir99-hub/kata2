# Kata 2 — Entrada y salida en Java

Lee un catálogo de libros desde un archivo TSV o desde memoria, cuenta los libros
por categoría y escribe el resumen en la consola o en un archivo de texto.

## Compilar y ejecutar

Con Java 21 y Maven, ejecuta desde la raíz del proyecto:

```text
mvn package
java -cp target/classes software.ulpgc.kata2.Main
```

## Clases principales

- `Book` representa un libro con título y categoría.
- `BookLoader` define el contrato de lectura y `TsvBookLoader` lee el TSV.
- `CategorySummary` cuenta los libros por categoría.
- `SummaryWriter` escribe el resultado.
- `Main` elige de dónde leer y dónde escribir.

## Verificación manual

En IntelliJ, ejecuta `Main` con estos valores en **Program arguments**:

| Argumentos | Resultado esperado |
| --- | --- |
| Vacío | Lee `datos/libros.tsv` y muestra Ciencia 2, Fantasía 1 y Novela 1. |
| `--memoria` | Muestra los mismos recuentos en consola. |
| `--memoria resumen.txt` | Guarda el resultado en `resumen.txt`. |
| `datos/no-existe.tsv` | Muestra «Ruta inexistente» y termina con código 1. |
| `--recurso` | Lee `catalogo.tsv` y muestra Aventura 2 y Ciencia 1. |
| `--recurso --salida-memoria` | Captura esos recuentos en memoria y los muestra en consola. |
## Repeticiones

- Día 1. Lectura desde archivo o memoria, con salida a consola o a archivo.
- Día 2. Añadí `--recurso` para leer `catalogo.tsv` desde los recursos del
  proyecto. Comprobé los recuentos con el catálogo nuevo y con el archivo original.
- Día 3. Añadí `--salida-memoria` para capturar el resumen en un
  `ByteArrayOutputStream`. Comprobé los recuentos en memoria y en un archivo de texto.
## Vídeo explicativo

[Ver la defensa de la Kata 2]( https://youtu.be/rBXoZwQK3AI?si=hn0-6MfLEoDCSTXJ )