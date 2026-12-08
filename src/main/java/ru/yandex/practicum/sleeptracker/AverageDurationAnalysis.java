package ru.yandex.practicum.sleeptracker;

import java.util.List;
import java.util.function.Function;

public final class AverageDurationAnalysis
        implements Function<List<SleepingSession>, SleepAnalysisResult<?>> {
    @Override
    public SleepAnalysisResult<Double> apply(List<SleepingSession> sessions) {
        return new SleepAnalysisResult<>("Средняя продолжительность (мин)",
                sessions.stream().mapToLong(SleepingSession::durationMinutes).average().orElse(0.0));
    }
}
