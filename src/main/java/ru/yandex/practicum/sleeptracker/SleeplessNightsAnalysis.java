package ru.yandex.practicum.sleeptracker;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public final class SleeplessNightsAnalysis
        implements Function<List<SleepingSession>, SleepAnalysisResult<?>> {
    @Override
    public SleepAnalysisResult<Long> apply(List<SleepingSession> sessions) {
        Map<LocalDate, List<SleepingSession>> slept = NightAnalysisSupport.sessionsByNight(sessions);
        long count = NightAnalysisSupport.nightDates(sessions)
                .filter(date -> !slept.containsKey(date))
                .count();
        return new SleepAnalysisResult<>("Количество бессонных ночей", count);
    }
}
