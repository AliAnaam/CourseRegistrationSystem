package com.university;

import java.util.HashSet;
import java.util.Set;

import java.util.Queue;
import java.util.ArrayDeque;

public class Course {

    private String courseCode;
    private int capacity;
    private Set<String> enrolledStudents;
    private Set<String> prerequisites;
    private Queue<String> waitlist;

    public Course(String courseCode, int capacity) {
        if (!isValidCourseCode(courseCode)) {
            throw new IllegalArgumentException(
                    "Invalid course code: must be 2-4 capital letters and 3 digits"
            );
        }

        if (capacity < 0) {
            throw new IllegalArgumentException(
                    "Capacity cannot be negative"
            );
        }

        this.courseCode = courseCode;
        this.capacity = capacity;
        this.enrolledStudents = new HashSet<>();
        this.prerequisites = new HashSet<>();
        this.waitlist = new ArrayDeque<>();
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

    public int getWaitlistCount() {
        return waitlist.size();
    }

    public boolean isWaitlisted(String studentId) {
        return waitlist.contains(studentId);
    }

        public boolean joinWaitlist(Student student) {

        if (student == null || !student.isEligible()) {
            return false;
        }

        if (!hasPrerequisitesMet(student)) {
            return false;
        }

        String studentId = student.getStudentId();

        if (studentId == null || studentId.isBlank()) {
            return false;
        }

        if (enrolledStudents.contains(studentId)) {
            return false;
        }

        if (waitlist.contains(studentId)) {
            return false;
        }

        if (!isFull()) {
            return false;
        }

        waitlist.offer(studentId);
        return true;
    }

        private void promoteNextStudent() {
        if (!isFull() && !waitlist.isEmpty()) {
            String studentId = waitlist.poll();
            enrolledStudents.add(studentId);
        }
    }
        public boolean withdrawStudent(String studentId) {
        if (!enrolledStudents.remove(studentId)) {
            return false;
        }

        promoteNextStudent();
        return true;
    }

    public boolean isEnrolled(String studentId) {
        return enrolledStudents.contains(studentId);
    }

    // Course code must be 2-4 capital letters followed by 3 digits, for example "SWE431"
    public static boolean isValidCourseCode(String courseCode) {
        return courseCode != null && courseCode.matches("[A-Z]{2,4}[0-9]{3}");
    }
}
