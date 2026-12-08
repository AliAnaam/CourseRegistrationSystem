package com.university;

import java.util.HashSet;
import java.util.Set;

public class Student {

    private String studentId;
    private boolean eligible;
    private Set<String> completedCourses;

    public Student(String studentId, boolean eligible) {
        if (!isValidStudentId(studentId)) {
            throw new IllegalArgumentException(
                    "Invalid student ID: must be exactly 7 digits"
            );
        }

        this.studentId = studentId;
        this.eligible = eligible;
        this.completedCourses = new HashSet<>();
    }

    public void addCompletedCourse(String courseCode) {
        if (courseCode != null && !courseCode.isBlank()) {
            completedCourses.add(courseCode.trim().toUpperCase());
        }
    }

    public boolean hasCompletedCourse(String courseCode) {
        if (courseCode == null) {
            return false;
        }
        return completedCourses.contains(courseCode.trim().toUpperCase());
    }

    public String getStudentId() {
        return studentId;
    }

    public boolean isEligible() {
        return eligible;
    }

    public void setEligible(boolean eligible) {
        this.eligible = eligible;
    }

    // Student ID must be exactly 7 digits, for example "2024001"
    public static boolean isValidStudentId(String studentId) {
        return studentId != null && studentId.matches("[0-9]{7}");
    }
}
