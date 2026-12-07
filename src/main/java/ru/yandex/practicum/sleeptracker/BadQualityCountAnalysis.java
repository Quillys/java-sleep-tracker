package ru.yandex.practicum.sleeptracker;

import java.util.List;
import java.util.function.Function;

public final class BadQualityCountAnalysis
        implements Function<List<SleepingSession>, SleepAnalysisResult<?>> {
    @Override
    public SleepAnalysisResult<Long> apply(List<SleepingSession> sessions) {
        return new SleepAnalysisResult<>("Количество сессий с плохим качеством",
                sessions.stream().filter(s -> s.quality() == SleepQuality.BAD).count());
    }
}
