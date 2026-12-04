package com.university;

import java.util.HashSet;
import java.util.Set;

public class Course {

    private String courseCode;
    private int capacity;

    private Set<String> enrolledStudents;

    public Course(String courseCode, int capacity) {

        if (capacity < 0) {
            throw new IllegalArgumentException(
                    "Capacity cannot be negative"
            );
        }

        this.courseCode = courseCode;
        this.capacity = capacity;
        this.enrolledStudents = new HashSet<>();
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
