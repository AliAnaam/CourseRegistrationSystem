package com.university;

import java.util.HashSet;
import java.util.Set;

public class Course {

    private String courseCode;
    private int capacity;
    private Set<String> enrolledStudents;
    private Set<String> prerequisites;

    public Course(String courseCode, int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException(
                    "Capacity cannot be negative"
            );
        }

        this.courseCode = courseCode;
        this.capacity = capacity;
        this.enrolledStudents = new HashSet<>();
        this.prerequisites = new HashSet<>();
    }

    public void addPrerequisite(String prerequisiteCourseCode) {
        if (prerequisiteCourseCode != null && !prerequisiteCourseCode.isBlank()) {
            prerequisites.add(prerequisiteCourseCode.trim().toUpperCase());
        }
    }

    public boolean hasPrerequisitesMet(Student student) {
        if (student == null) {
            return false;
        }
        for (String prereq : prerequisites) {
            if (!student.hasCompletedCourse(prereq)) {
                return false;
            }
        }
        return true;
    }

    public EnrollmentResult enrollStudent(Student student) {
        if (student == null || !student.isEligible()) {
            return EnrollmentResult.NOT_ELIGIBLE;
        }

        if (!hasPrerequisitesMet(student)) {
            return EnrollmentResult.PREREQUISITES_NOT_MET;
        }

        return enrollStudent(student.getStudentId());
    }

    public EnrollmentResult enrollStudent(String studentId) {

        // Check duplicate enrollment
        if (enrolledStudents.contains(studentId)) {
            return EnrollmentResult.ALREADY_ENROLLED;
        }

        // Check course capacity
        if (isFull()) {
            return EnrollmentResult.COURSE_FULL;
        }

        // Register student
        enrolledStudents.add(studentId);

        return EnrollmentResult.ENROLLED;
    }

    public boolean isFull() {
        return enrolledStudents.size() >= capacity;
    }

    public int getEnrolledCount() {
        return enrolledStudents.size();
    }

    public String getCourseCode() {
        return courseCode;
    }

    public int getCapacity() {
        return capacity;
    }
}