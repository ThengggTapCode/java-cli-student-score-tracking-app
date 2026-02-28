package io.github.thengggtapcode.studentscoretracking.util;

public class StringUtils {
    public static String capitaliseName(String name) {
        return name.substring(0,1).toUpperCase() + name.substring(1).toLowerCase();
    }
    public static String[] splitFullNameInput(String fullName) {
        return fullName.split(" ");
    }
    public static String fullNameClean(String fullName) {
        String cleanedName = fullName.replaceAll("[^a-zA-ZÀ-ỹ\\s]", "");
        cleanedName = cleanedName.trim().replaceAll("//s+", " ");
        return cleanedName;
    }
}