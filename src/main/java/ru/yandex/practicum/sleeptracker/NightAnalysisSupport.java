package ru.yandex.practicum.sleeptracker;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

final class NightAnalysisSupport {
    private NightAnalysisSupport() {
    }

    // Дата ночи — дата её полуночи. С 12:00 начинается следующий условный день.
    static LocalDate nightDate(LocalDateTime start) {
        return start.toLocalTime().isBefore(LocalTime.NOON)
                ? start.toLocalDate()
                : start.toLocalDate().plusDays(1);
    }

    static Stream<LocalDate> nightDates(List<SleepingSession> sessions) {
        if (sessions.isEmpty()) {
            return Stream.empty();
        }
        LocalDate first = sessions.stream()
                .map(SleepingSession::start)
                .min(Comparator.naturalOrder())
                .map(NightAnalysisSupport::nightDate)
                .orElseThrow();
        LocalDate last = sessions.stream()
                .map(SleepingSession::end)
                .max(Comparator.naturalOrder())
                .map(LocalDateTime::toLocalDate)
                .orElseThrow();

        if (first.isAfter(last)) {
            return Stream.empty();
        }

        return first.datesUntil(last.plusDays(1));
    }

    // Пересечение должно иметь положительную длительность: [00:00, 06:00).
    static boolean intersectsNight(SleepingSession session, LocalDate date) {
        LocalDateTime midnight = date.atStartOfDay();
        return session.start().isBefore(midnight.plusHours(6))
                && session.end().isAfter(midnight);
    }

    // Индексируем только реально пересекающиеся ночи, сохраняя все сессии каждой ночи.
    static Map<LocalDate, List<SleepingSession>> sessionsByNight(List<SleepingSession> sessions) {
        return sessions.stream()
                .flatMap(s -> s.start().toLocalDate()
                        .datesUntil(s.end().toLocalDate().plusDays(1))
                        .filter(date -> intersectsNight(s, date))
                        .map(date -> Map.entry(date, s)))
                .collect(Collectors.groupingBy(Map.Entry::getKey,
                        Collectors.mapping(Map.Entry::getValue, Collectors.toList())));
    }
}
