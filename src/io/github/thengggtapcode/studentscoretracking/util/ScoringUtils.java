package io.github.thengggtapcode.studentscoretracking.util;

import java.io.FileOutputStream;
import java.lang.classfile.Attribute;
import java.util.ArrayList;

public class ScoringUtils {
//     Numeric subjects scoring
    public static Double numericAverageTermScoreCalculate(ArrayList<Double> regularScore, Double midTermScore, Double lastTermScore, int numberOfRegularScores) {
        double sumOfRegularScore = 0;
        for (Double score : regularScore) { sumOfRegularScore += score; }
        return (sumOfRegularScore + 2*midTermScore + 3*lastTermScore) / (numberOfRegularScores + 5);
    }
    public static Double numericAverageYearScoreCalculate(Double averageFirstTerm, Double averageSecondTerm) {
        return (averageFirstTerm + 2*averageSecondTerm) / 3;
    }

//    Pass or Fail subjects scoring
    public static String termsPassOrFailCalculate(ArrayList<String> regularScore, String midTermScore, String lastTermScore) {
        for (String score : regularScore) {
            if (score.equals("Fail")) return "Fail";
        }
        if (midTermScore.equals("Fail")) return "Fail";
        if (lastTermScore.equals("Fail")) return "Fail";
        return "Pass";
    }
    public static String yearsPassOrFailCalculate(String secondTermScore) {
        if (secondTermScore.equals("Pass"))
            return "Pass";
        return "Fail";
    }
}