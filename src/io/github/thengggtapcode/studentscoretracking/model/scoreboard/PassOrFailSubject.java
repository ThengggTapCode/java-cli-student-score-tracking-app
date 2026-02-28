package io.github.thengggtapcode.studentscoretracking.model.scoreboard;

import java.util.ArrayList;

public class PassOrFailSubject extends Subject<String> {
    public PassOrFailSubject(String subjectName, byte maxRegularScoreCount) {
        super(subjectName, maxRegularScoreCount);
        this.regularScores = new ArrayList<>();
        this.midTermScore = null;
        this.lastTermScore = null;
        this.averageTermScore = null;
        this.averageYearScore = null;
        this.comment = null;
    }
}
