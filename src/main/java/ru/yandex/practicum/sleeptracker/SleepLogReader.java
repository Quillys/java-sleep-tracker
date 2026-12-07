package ru.yandex.practicum.sleeptracker;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.List;
import java.util.Locale;
import java.util.stream.IntStream;

public final class SleepLogReader {
    private static final DateTimeFormatter FORMAT =
            DateTimeFormatter.ofPattern("dd.MM.uu HH:mm", Locale.ROOT)
                    .withResolverStyle(ResolverStyle.STRICT);

    private SleepLogReader() {
    }

    public static List<SleepingSession> read(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        return IntStream.range(0, lines.size())
                .filter(i -> !lines.get(i).isBlank())
                .mapToObj(i -> parse(lines.get(i), i + 1))
                .toList();
    }

    public static SleepingSession parse(String line, int lineNumber) {
        try {
            String[] parts = line.replaceFirst("^\\uFEFF", "").split(";", -1);
            if (parts.length != 3) {
                throw new IllegalArgumentException("Ожидалось три поля");
            }
            return new SleepingSession(
                    LocalDateTime.parse(parts[0].strip(), FORMAT),
                    LocalDateTime.parse(parts[1].strip(), FORMAT),
                    SleepQuality.valueOf(parts[2].strip()));
        } catch (IllegalArgumentException | java.time.DateTimeException e) {
            throw new IllegalArgumentException("Строка " + lineNumber + ": " + e.getMessage(), e);
        }
    }
}
