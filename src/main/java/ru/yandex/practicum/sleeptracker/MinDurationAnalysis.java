package ru.yandex.practicum.sleeptracker;

import java.util.List;
import java.util.function.Function;

public final class MinDurationAnalysis
        implements Function<List<SleepingSession>, SleepAnalysisResult<?>> {
    @Override
    public SleepAnalysisResult<Long> apply(List<SleepingSession> sessions) {
        return new SleepAnalysisResult<>("Минимальная продолжительность (мин)",
                sessions.stream().mapToLong(SleepingSession::durationMinutes).min().orElse(0L));
    }
}
