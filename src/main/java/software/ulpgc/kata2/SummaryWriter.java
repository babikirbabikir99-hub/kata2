package software.ulpgc.kata2;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public final class SummaryWriter {
    public void write(Map<String, Long> summary, OutputStream output) throws IOException {
        var text = new StringBuilder("Libros por categoría\n");

        if (summary.isEmpty()) {
            text.append("Sin libros.\n");
        }

        summary.forEach((category, count) ->
                text.append(category).append(": ").append(count).append('\n'));

        output.write(text.toString().getBytes(StandardCharsets.UTF_8));
        output.flush();
    }
}