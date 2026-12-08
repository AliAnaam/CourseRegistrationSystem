package com.university;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EligibilityAndPrerequisitesTest {

    @Test
    void shouldEnrollWhenPrerequisiteIsCompleted() {
        Course course = new Course("SWE301", 25);
        course.addPrerequisite("SWE201");

        Student student = new Student("2024010", true);
        student.addCompletedCourse("SWE201");

        EnrollmentResult result = course.enrollStudent(student);

        assertEquals(EnrollmentResult.ENROLLED, result);
        assertEquals(1, course.getEnrolledCount());
    }

    @Test
    void shouldRejectWhenPrerequisiteIsMissing() {
        Course course = new Course("SWE301", 25);
        course.addPrerequisite("SWE201");

        Student student = new Student("2024011", true);

        EnrollmentResult result = course.enrollStudent(student);

        assertEquals(EnrollmentResult.PREREQUISITES_NOT_MET, result);
        assertEquals(0, course.getEnrolledCount());
    }

    @Test
    void shouldRejectWhenStudentIsNotEligible() {
        Course course = new Course("SWE301", 25);
        course.addPrerequisite("SWE201");

        Student student = new Student("2024012", false);
        student.addCompletedCourse("SWE201");

        EnrollmentResult result = course.enrollStudent(student);

        assertEquals(EnrollmentResult.NOT_ELIGIBLE, result);
        assertEquals(0, course.getEnrolledCount());
    }

    @Test
    void shouldRejectWhenOnlyOneOfTwoPrerequisitesIsCompleted() {
        Course course = new Course("SWE401", 20);
        course.addPrerequisite("SWE201");
        course.addPrerequisite("CS102");

        Student student = new Student("2024013", true);
        student.addCompletedCourse("SWE201");

        EnrollmentResult result = course.enrollStudent(student);

        assertEquals(EnrollmentResult.PREREQUISITES_NOT_MET, result);
        assertEquals(0, course.getEnrolledCount());
    }
}
