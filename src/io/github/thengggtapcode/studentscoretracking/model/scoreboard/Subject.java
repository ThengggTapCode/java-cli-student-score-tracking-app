package io.github.thengggtapcode.studentscoretracking.model.scoreboard;

import java.util.ArrayList;

abstract class Subject<T> {
    // attributes
    protected String subjectName;
    protected byte maxRegularScoreCount;
    protected ArrayList<T> regularScores;
    protected T midTermScore;
    protected T lastTermScore;
    protected T averageTermScore;
    protected T averageYearScore;
    protected String comment;

    // constructor
    public Subject(String subjectName, byte maxRegularScoreCount) {
        this.subjectName = subjectName;
        this.maxRegularScoreCount = maxRegularScoreCount;
        this.comment = null;
    }

    // methods
    public void setRegularScore(int selectedIndex, T score) {
        if (regularScores.size() < maxRegularScoreCount)
            regularScores.add(score);
        else if (selectedIndex+1 <= maxRegularScoreCount)
            regularScores.set(selectedIndex, score);
    }


}
