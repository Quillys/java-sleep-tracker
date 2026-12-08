package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;

class SleepTrackerAppTest {
    @Test
    void countNormal() {
        SleepTestCases.countNormal();
    }

    @Test
    void countEmpty() {
        SleepTestCases.countEmpty();
    }

    @Test
    void minNormal() {
        SleepTestCases.minNormal();
    }

    @Test
    void minEmpty() {
        SleepTestCases.minEmpty();
    }

    @Test
    void maxNormal() {
        SleepTestCases.maxNormal();
    }

    @Test
    void maxEmpty() {
        SleepTestCases.maxEmpty();
    }

    @Test
    void averageNormal() {
        SleepTestCases.averageNormal();
    }

    @Test
    void averageFraction() {
        SleepTestCases.averageFraction();
    }

    @Test
    void averageEmpty() {
        SleepTestCases.averageEmpty();
    }

    @Test
    void badNormal() {
        SleepTestCases.badNormal();
    }

    @Test
    void badNone() {
        SleepTestCases.badNone();
    }

    @Test
    void badEmpty() {
        SleepTestCases.badEmpty();
    }

    @Test
    void sleeplessEmpty() {
        SleepTestCases.sleeplessEmpty();
    }

    @Test
    void nightOverMidnight() {
        SleepTestCases.nightOverMidnight();
    }

    @Test
    void nightEarlyEvening() {
        SleepTestCases.nightEarlyEvening();
    }

    @Test
    void nightAfterMidnight() {
        SleepTestCases.nightAfterMidnight();
    }

    @Test
    void nightFullyInside() {
        SleepTestCases.nightFullyInside();
    }

    @Test
    void sleeplessEvening() {
        SleepTestCases.sleeplessEvening();
    }

    @Test
    void sleeplessMorning() {
        SleepTestCases.sleeplessMorning();
    }

    @Test
    void boundaryMidnight() {
        SleepTestCases.boundaryMidnight();
    }

    @Test
    void boundarySix() {
        SleepTestCases.boundarySix();
    }

    @Test
    void boundaryMinute() {
        SleepTestCases.boundaryMinute();
    }

    @Test
    void multipleSessionsOneNight() {
        SleepTestCases.multipleSessionsOneNight();
    }

    @Test
    void monthTransition() {
        SleepTestCases.monthTransition();
    }

    @Test
    void yearTransition() {
        SleepTestCases.yearTransition();
    }

    @Test
    void noonBoundary() {
        SleepTestCases.noonBoundary();
    }

    @Test
    void longSession() {
        SleepTestCases.longSession();
    }

    @Test
    void finalEvening() {
        SleepTestCases.finalEvening();
    }

    @Test
    void noFutureNightAfterLongMorning() {
        SleepTestCases.noFutureNightAfterLongMorning();
    }

    @Test
    void owl() {
        SleepTestCases.owl();
    }

    @Test
    void owlAfterMidnight() {
        SleepTestCases.owlAfterMidnight();
    }

    @Test
    void lark() {
        SleepTestCases.lark();
    }

    @Test
    void pigeon() {
        SleepTestCases.pigeon();
    }

    @Test
    void tie() {
        SleepTestCases.tie();
    }

    @Test
    void owlPlurality() {
        SleepTestCases.owlPlurality();
    }

    @Test
    void larkPlurality() {
        SleepTestCases.larkPlurality();
    }

    @Test
    void pigeonPlurality() {
        SleepTestCases.pigeonPlurality();
    }

    @Test
    void ignoreNaps() {
        SleepTestCases.ignoreNaps();
    }

    @Test
    void noNight() {
        SleepTestCases.noNight();
    }

    @Test
    void emptyChronotype() {
        SleepTestCases.emptyChronotype();
    }

    @Test
    void owlStartBoundary() {
        SleepTestCases.owlStartBoundary();
    }

    @Test
    void owlEndBoundary() {
        SleepTestCases.owlEndBoundary();
    }

    @Test
    void larkStartBoundary() {
        SleepTestCases.larkStartBoundary();
    }

    @Test
    void larkEndBoundary() {
        SleepTestCases.larkEndBoundary();
    }

    @Test
    void splitNightOneVote() {
        SleepTestCases.splitNightOneVote();
    }

    @Test
    void parseWhitespace() {
        SleepTestCases.parseWhitespace();
    }

    @Test
    void parseBom() {
        SleepTestCases.parseBom();
    }

    @Test
    void invalidDate() {
        SleepTestCases.invalidDate();
    }

    @Test
    void invalidQuality() {
        SleepTestCases.invalidQuality();
    }

    @Test
    void reverseInterval() {
        SleepTestCases.reverseInterval();
    }

    @Test
    void zeroDuration() {
        SleepTestCases.zeroDuration();
    }

    @Test
    void missingField() {
        SleepTestCases.missingField();
    }

    @Test
    void readFile() {
        SleepTestCases.readFile();
    }

}
