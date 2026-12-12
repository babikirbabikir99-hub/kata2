package software.ulpgc.kata2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public final class TsvBookLoader implements BookLoader {
    @Override
    public List<Book> load(InputStream input) throws IOException {
        var reader = new BufferedReader(
                new InputStreamReader(input, StandardCharsets.UTF_8));

        String header = reader.readLine();
        if (header == null) {
            return List.of();
        }
        if (!header.equals("titulo\tcategoria")) {
            throw new IllegalArgumentException(
                    "Línea 1: se esperaba la cabecera titulo y categoria separada por tabulación.");
        }

        List<Book> books = new ArrayList<>();
        int lineNumber = 1;
        String line;

        while ((line = reader.readLine()) != null) {
            lineNumber++;
            String[] fields = line.split("\t", -1);

            if (fields.length != 2 || fields[0].isBlank() || fields[1].isBlank()) {
                throw new IllegalArgumentException(
                        "Línea " + lineNumber + ": indica un título y una categoría separados por tabulación.");
            }

            books.add(new Book(fields[0].strip(), fields[1].strip()));
        }

        return books;
    }
}