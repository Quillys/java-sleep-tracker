package ru.yandex.practicum.sleeptracker;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public final class ChronotypeAnalysis
        implements Function<List<SleepingSession>, SleepAnalysisResult<?>> {
    @Override
    public SleepAnalysisResult<Chronotype> apply(List<SleepingSession> sessions) {
        Map<Chronotype, Long> counts = NightAnalysisSupport.sessionsByNight(sessions)
                .entrySet().stream()
                .map(entry -> classify(entry.getKey(), entry.getValue()))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        long owl = counts.getOrDefault(Chronotype.OWL, 0L);
        long lark = counts.getOrDefault(Chronotype.LARK, 0L);
        long pigeon = counts.getOrDefault(Chronotype.PIGEON, 0L);
        Chronotype result = owl > lark && owl > pigeon ? Chronotype.OWL
                : lark > owl && lark > pigeon ? Chronotype.LARK : Chronotype.PIGEON;
        return new SleepAnalysisResult<>("Хронотип", result);
    }

    private Chronotype classify(LocalDate date, List<SleepingSession> sessions) {
        LocalDateTime start = sessions.stream().map(SleepingSession::start)
                .min(Comparator.naturalOrder()).orElseThrow();
        LocalDateTime end = sessions.stream().map(SleepingSession::end)
                .max(Comparator.naturalOrder()).orElseThrow();
        LocalDateTime midnight = date.atStartOfDay();

        if (start.isAfter(midnight.minusHours(1)) && end.isAfter(midnight.plusHours(9))) {
            return Chronotype.OWL;
        }
        if (start.isBefore(midnight.minusHours(2)) && end.isBefore(midnight.plusHours(7))) {
            return Chronotype.LARK;
        }
        return Chronotype.PIGEON;
    }
}
