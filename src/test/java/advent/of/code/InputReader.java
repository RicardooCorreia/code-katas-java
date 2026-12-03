package advent.of.code;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public final class InputReader {

    private InputReader() {
    }

    public static <T> List<T> readLines(String resource, Function<String, T> parser) {
        try {
            return Files.readAllLines(Path.of("src/test/resources", resource)).stream()
                    .map(parser)
                    .toList();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public static String read(String resource) {
        try {
            return Files.readAllLines(Path.of("src/test/resources", resource)).stream()
                    .collect(Collectors.joining(System.lineSeparator()));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
