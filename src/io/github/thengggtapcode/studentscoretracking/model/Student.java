package io.github.thengggtapcode.studentscoretracking.model;

public class Student {
    private String fullName;
    private String dateOfBirth; // dd/mm/yyyy
    private String gender;

    public Student(String fullName, String dateOfBirth, String gender) {
        this.fullName = fullName;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
    }
}