package ru.yandex.practicum.sleeptracker;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public final class SleepTestCases {
    private static SleepingSession s(String line) {
        return SleepLogReader.parse(line, 1);
    }

    private static List<SleepingSession> sample() {
        return List.of(s("01.10.25 23:00;02.10.25 08:00;GOOD"),
                s("02.10.25 14:00;02.10.25 14:30;NORMAL"),
                s("02.10.25 23:00;03.10.25 05:00;BAD"));
    }

    private static long nights(String... lines) {
        return new SleeplessNightsAnalysis().apply(Arrays.stream(lines).map(SleepTestCases::s).toList()).value();
    }

    private static Chronotype type(String... lines) {
        return new ChronotypeAnalysis().apply(Arrays.stream(lines).map(SleepTestCases::s).toList()).value();
    }

    private static void eq(Object expected, Object actual) {
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError("Expected " + expected + ", got " + actual);
        }
    }

    private static void reject(String line) {
        try {
            s(line);
            throw new AssertionError("Invalid line was accepted: " + line);
        } catch (IllegalArgumentException expected) {
            if (!expected.getMessage().startsWith("Строка 1:")) {
                throw new AssertionError("Missing line number", expected);
            }
        }
    }

    static void countNormal() {
        eq(3L, new SessionCountAnalysis().apply(sample()).value());
    }

    static void countEmpty() {
        eq(0L, new SessionCountAnalysis().apply(List.of()).value());
    }

    static void minNormal() {
        eq(30L, new MinDurationAnalysis().apply(sample()).value());
    }

    static void minEmpty() {
        eq(0L, new MinDurationAnalysis().apply(List.of()).value());
    }

    static void maxNormal() {
        eq(540L, new MaxDurationAnalysis().apply(sample()).value());
    }

    static void maxEmpty() {
        eq(0L, new MaxDurationAnalysis().apply(List.of()).value());
    }

    static void averageNormal() {
        eq(310.0, new AverageDurationAnalysis().apply(sample()).value());
    }

    static void averageFraction() {
        eq(1.5, new AverageDurationAnalysis().apply(List.of(s("01.10.25 07:00;01.10.25 07:01;GOOD"), s("01.10.25 08:00;01.10.25 08:02;GOOD"))).value());
    }

    static void averageEmpty() {
        eq(0.0, new AverageDurationAnalysis().apply(List.of()).value());
    }

    static void badNormal() {
        eq(1L, new BadQualityCountAnalysis().apply(sample()).value());
    }

    static void badNone() {
        eq(0L, new BadQualityCountAnalysis().apply(List.of(s("01.10.25 23:00;02.10.25 08:00;GOOD"))).value());
    }

    static void badEmpty() {
        eq(0L, new BadQualityCountAnalysis().apply(List.of()).value());
    }

    static void sleeplessEmpty() {
        eq(0L, nights());
    }

    static void nightOverMidnight() {
        eq(0L, nights("01.10.25 23:00;02.10.25 08:00;GOOD"));
    }

    static void nightEarlyEvening() {
        eq(0L, nights("01.10.25 19:00;02.10.25 05:00;GOOD"));
    }

    static void nightAfterMidnight() {
        eq(0L, nights("02.10.25 01:00;02.10.25 10:00;GOOD"));
    }

    static void nightFullyInside() {
        eq(0L, nights("02.10.25 02:00;02.10.25 05:00;GOOD"));
    }

    static void sleeplessEvening() {
        eq(1L, nights("01.10.25 17:00;01.10.25 23:00;NORMAL"));
    }

    static void sleeplessMorning() {
        eq(1L, nights("02.10.25 07:00;02.10.25 11:00;NORMAL"));
    }

    static void boundaryMidnight() {
        eq(1L, nights("01.10.25 22:00;02.10.25 00:00;GOOD"));
    }

    static void boundarySix() {
        eq(1L, nights("02.10.25 06:00;02.10.25 10:00;GOOD"));
    }

    static void boundaryMinute() {
        eq(0L, nights("02.10.25 05:59;02.10.25 06:00;GOOD"));
    }

    static void multipleSessionsOneNight() {
        eq(0L, nights("01.10.25 23:00;02.10.25 02:00;GOOD", "02.10.25 03:00;02.10.25 05:00;NORMAL"));
    }

    static void monthTransition() {
        eq(2L, nights("29.10.25 23:00;30.10.25 08:00;GOOD", "01.11.25 23:00;02.11.25 08:00;GOOD"));
    }

    static void yearTransition() {
        eq(1L, nights("30.12.25 23:00;31.12.25 08:00;GOOD", "01.01.26 23:00;02.01.26 08:00;GOOD"));
    }

    static void noonBoundary() {
        eq(1L, nights("01.10.25 12:00;01.10.25 13:00;GOOD"));
    }

    static void longSession() {
        eq(0L, nights("01.10.25 23:00;03.10.25 10:00;GOOD"));
    }

    static void finalEvening() {
        eq(1L, nights("01.10.25 23:00;02.10.25 08:00;GOOD", "02.10.25 17:00;02.10.25 23:00;NORMAL"));
    }

    static void noFutureNightAfterLongMorning() {
        eq(0L, nights("01.10.25 23:00;02.10.25 14:00;GOOD"));
    }

    static void owl() {
        eq(Chronotype.OWL, type("01.10.25 23:30;02.10.25 09:30;GOOD"));
    }

    static void owlAfterMidnight() {
        eq(Chronotype.OWL, type("02.10.25 01:00;02.10.25 10:00;GOOD"));
    }

    static void lark() {
        eq(Chronotype.LARK, type("01.10.25 21:30;02.10.25 06:30;GOOD"));
    }

    static void pigeon() {
        eq(Chronotype.PIGEON, type("01.10.25 22:30;02.10.25 08:00;GOOD"));
    }

    static void tie() {
        eq(Chronotype.PIGEON, type("01.10.25 23:30;02.10.25 09:30;GOOD", "02.10.25 21:30;03.10.25 06:30;GOOD"));
    }

    static void owlPlurality() {
        eq(Chronotype.OWL, type("01.10.25 23:30;02.10.25 09:30;GOOD", "02.10.25 21:30;03.10.25 06:30;GOOD", "03.10.25 23:45;04.10.25 10:00;GOOD"));
    }

    static void larkPlurality() {
        eq(Chronotype.LARK, type("01.10.25 21:00;02.10.25 06:00;GOOD", "02.10.25 21:30;03.10.25 06:30;GOOD", "03.10.25 23:45;04.10.25 10:00;GOOD"));
    }

    static void pigeonPlurality() {
        eq(Chronotype.PIGEON, type("01.10.25 22:30;02.10.25 08:00;GOOD", "02.10.25 22:30;03.10.25 08:00;GOOD", "03.10.25 23:45;04.10.25 10:00;GOOD"));
    }

    static void ignoreNaps() {
        eq(Chronotype.OWL, type("01.10.25 23:30;02.10.25 09:30;GOOD", "02.10.25 13:00;02.10.25 14:00;NORMAL", "03.10.25 07:00;03.10.25 11:00;GOOD"));
    }

    static void noNight() {
        eq(Chronotype.PIGEON, type("01.10.25 14:00;01.10.25 15:00;GOOD"));
    }

    static void emptyChronotype() {
        eq(Chronotype.PIGEON, type());
    }

    static void owlStartBoundary() {
        eq(Chronotype.PIGEON, type("01.10.25 23:00;02.10.25 10:00;GOOD"));
    }

    static void owlEndBoundary() {
        eq(Chronotype.PIGEON, type("01.10.25 23:30;02.10.25 09:00;GOOD"));
    }

    static void larkStartBoundary() {
        eq(Chronotype.PIGEON, type("01.10.25 22:00;02.10.25 06:00;GOOD"));
    }

    static void larkEndBoundary() {
        eq(Chronotype.PIGEON, type("01.10.25 21:00;02.10.25 07:00;GOOD"));
    }

    static void splitNightOneVote() {
        eq(Chronotype.PIGEON, type("01.10.25 23:30;02.10.25 02:00;GOOD", "02.10.25 03:00;02.10.25 10:00;GOOD", "02.10.25 21:00;03.10.25 06:00;GOOD"));
    }

    static void parseWhitespace() {
        eq(SleepQuality.BAD, s("01.10.25 23:00;02.10.25 06:00;BAD ").quality());
    }

    static void parseBom() {
        eq(SleepQuality.GOOD, s("\uFEFF01.10.25 23:00;02.10.25 06:00;GOOD").quality());
    }

    static void invalidDate() {
        reject("31.02.25 23:00;02.03.25 06:00;GOOD");
    }

    static void invalidQuality() {
        reject("01.10.25 23:00;02.10.25 06:00;UNKNOWN");
    }

    static void reverseInterval() {
        reject("02.10.25 23:00;02.10.25 06:00;GOOD");
    }

    static void zeroDuration() {
        reject("01.10.25 23:00;01.10.25 23:00;GOOD");
    }

    static void missingField() {
        reject("01.10.25 23:00;GOOD");
    }

    static void readFile() {
        try {
            Path path = Files.createTempFile("sleep-log", ".txt");
            try {
                Files.writeString(path, "01.10.25 23:00;02.10.25 06:00;GOOD\n\n02.10.25 23:00;03.10.25 06:00;BAD\n");
                eq(2, SleepLogReader.read(path).size());
            } finally {
                Files.deleteIfExists(path);
            }
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public static void main(String[] args) {
        countNormal();
        System.out.println("PASS countNormal");
        countEmpty();
        System.out.println("PASS countEmpty");
        minNormal();
        System.out.println("PASS minNormal");
        minEmpty();
        System.out.println("PASS minEmpty");
        maxNormal();
        System.out.println("PASS maxNormal");
        maxEmpty();
        System.out.println("PASS maxEmpty");
        averageNormal();
        System.out.println("PASS averageNormal");
        averageFraction();
        System.out.println("PASS averageFraction");
        averageEmpty();
        System.out.println("PASS averageEmpty");
        badNormal();
        System.out.println("PASS badNormal");
        badNone();
        System.out.println("PASS badNone");
        badEmpty();
        System.out.println("PASS badEmpty");
        sleeplessEmpty();
        System.out.println("PASS sleeplessEmpty");
        nightOverMidnight();
        System.out.println("PASS nightOverMidnight");
        nightEarlyEvening();
        System.out.println("PASS nightEarlyEvening");
        nightAfterMidnight();
        System.out.println("PASS nightAfterMidnight");
        nightFullyInside();
        System.out.println("PASS nightFullyInside");
        sleeplessEvening();
        System.out.println("PASS sleeplessEvening");
        sleeplessMorning();
        System.out.println("PASS sleeplessMorning");
        boundaryMidnight();
        System.out.println("PASS boundaryMidnight");
        boundarySix();
        System.out.println("PASS boundarySix");
        boundaryMinute();
        System.out.println("PASS boundaryMinute");
        multipleSessionsOneNight();
        System.out.println("PASS multipleSessionsOneNight");
        monthTransition();
        System.out.println("PASS monthTransition");
        yearTransition();
        System.out.println("PASS yearTransition");
        noonBoundary();
        System.out.println("PASS noonBoundary");
        longSession();
        System.out.println("PASS longSession");
        finalEvening();
        System.out.println("PASS finalEvening");
        noFutureNightAfterLongMorning();
        System.out.println("PASS noFutureNightAfterLongMorning");
        owl();
        System.out.println("PASS owl");
        owlAfterMidnight();
        System.out.println("PASS owlAfterMidnight");
        lark();
        System.out.println("PASS lark");
        pigeon();
        System.out.println("PASS pigeon");
        tie();
        System.out.println("PASS tie");
        owlPlurality();
        System.out.println("PASS owlPlurality");
        larkPlurality();
        System.out.println("PASS larkPlurality");
        pigeonPlurality();
        System.out.println("PASS pigeonPlurality");
        ignoreNaps();
        System.out.println("PASS ignoreNaps");
        noNight();
        System.out.println("PASS noNight");
        emptyChronotype();
        System.out.println("PASS emptyChronotype");
        owlStartBoundary();
        System.out.println("PASS owlStartBoundary");
        owlEndBoundary();
        System.out.println("PASS owlEndBoundary");
        larkStartBoundary();
        System.out.println("PASS larkStartBoundary");
        larkEndBoundary();
        System.out.println("PASS larkEndBoundary");
        splitNightOneVote();
        System.out.println("PASS splitNightOneVote");
        parseWhitespace();
        System.out.println("PASS parseWhitespace");
        parseBom();
        System.out.println("PASS parseBom");
        invalidDate();
        System.out.println("PASS invalidDate");
        invalidQuality();
        System.out.println("PASS invalidQuality");
        reverseInterval();
        System.out.println("PASS reverseInterval");
        zeroDuration();
        System.out.println("PASS zeroDuration");
        missingField();
        System.out.println("PASS missingField");
        readFile();
        System.out.println("PASS readFile");
        System.out.println("Passed: 53/53");
    }
}
