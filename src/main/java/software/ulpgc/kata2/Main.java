package software.ulpgc.kata2;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

public final class Main {
    private static final String DEMO = "titulo\tcategoria\n"
            + "Órbitas\tCiencia\n"
            + "La torre\tFantasía\n"
            + "El jardín\tNovela\n"
            + "Laboratorio lunar\tCiencia\n";

    public static void main(String[] args) {
        if (args.length > 2) {
            System.err.println(
                    "Uso: Main [entrada.tsv | --memoria | --recurso] [salida.txt | --salida-memoria]");
            System.exit(1);
            return;
        }

        String source = args.length == 0 ? "datos/libros.tsv" : args[0];

        try (InputStream input = openSource(source)) {
            BookLoader loader = new TsvBookLoader();
            var summary = new CategorySummary().count(loader.load(input));
            var writer = new SummaryWriter();

            if (args.length < 2) {
                writer.write(summary, System.out);
            } else if (args[1].equals("--salida-memoria")) {
                var output = new ByteArrayOutputStream();
                writer.write(summary, output);
                System.out.println("Resumen capturado en memoria:");
                System.out.print(output.toString(StandardCharsets.UTF_8));
            } else {
                try (var output = Files.newOutputStream(Path.of(args[1]))) {
                    writer.write(summary, output);
                }
            }
        } catch (NoSuchFileException error) {
            System.err.println("Ruta inexistente: " + error.getFile());
            System.exit(1);
        } catch (IOException | IllegalArgumentException error) {
            System.err.println("Error: " + error.getMessage());
            System.exit(1);
        }
    }

    private static InputStream openSource(String source) throws IOException {
        if (source.equals("--memoria")) {
            return new ByteArrayInputStream(DEMO.getBytes(StandardCharsets.UTF_8));
        }
        if (source.equals("--recurso")) {
            InputStream input = Main.class.getResourceAsStream("/catalogo.tsv");
            if (input == null) {
                throw new NoSuchFileException("catalogo.tsv");
            }
            return input;
        }
        return Files.newInputStream(Path.of(source));
    }
}