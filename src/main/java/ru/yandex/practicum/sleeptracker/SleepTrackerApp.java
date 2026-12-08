package ru.yandex.practicum.sleeptracker;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;

public final class SleepTrackerApp {
    private static final List<Function<List<SleepingSession>, SleepAnalysisResult<?>>> ANALYSES =
            List.of(new SessionCountAnalysis(), new MinDurationAnalysis(),
                    new MaxDurationAnalysis(), new AverageDurationAnalysis(),
                    new BadQualityCountAnalysis(), new SleeplessNightsAnalysis(),
                    new ChronotypeAnalysis());

    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Использование: java -jar sleep-tracker-analyzer.jar <путь к логу>");
            return;
        }
        try {
            List<SleepingSession> sessions = SleepLogReader.read(Path.of(args[0]));
            if (sessions.isEmpty()) {
                System.out.println("Лог пуст: статистические данные отсутствуют.");
            }
            ANALYSES.stream()
                    .map(analysis -> analysis.apply(sessions))
                    .forEach(result -> {
                        Object value = result.value();
                        String formatted = value instanceof Double number
                                ? String.format(Locale.ROOT, "%.2f", number) : String.valueOf(value);
                        System.out.println(result.description() + ": " + formatted);
                    });
        } catch (IOException | IllegalArgumentException e) {
            System.err.println("Ошибка чтения лога сна: " + e.getMessage());
        }
    }
}
