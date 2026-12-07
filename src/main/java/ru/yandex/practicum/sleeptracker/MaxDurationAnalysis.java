package ru.yandex.practicum.sleeptracker;

import java.util.List;
import java.util.function.Function;

public final class MaxDurationAnalysis
        implements Function<List<SleepingSession>, SleepAnalysisResult<?>> {
    @Override
    public SleepAnalysisResult<Long> apply(List<SleepingSession> sessions) {
        return new SleepAnalysisResult<>("Максимальная продолжительность (мин)",
                sessions.stream().mapToLong(SleepingSession::durationMinutes).max().orElse(0L));
    }
}
