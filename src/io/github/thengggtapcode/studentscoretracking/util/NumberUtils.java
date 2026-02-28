package io.github.thengggtapcode.studentscoretracking.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class NumberUtils {
    public static Double scoreRounding(Double score) {
        BigDecimal bd = new BigDecimal(Double.toString(score));
        bd = bd.setScale(1, RoundingMode.HALF_UP);
        return bd.doubleValue();
    }

    public static boolean tenPointScoreValidation(Double score) {
        return score >= 0.0 && score <= 10.0;
    }
}
