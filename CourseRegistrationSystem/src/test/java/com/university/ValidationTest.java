package com.university;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class ValidationTest {

    // Test 1: Valid input
    // A student with a 7-digit ID is created and can enroll in a course with a valid code.
    @Test
    void shouldEnrollStudentWithValidIdInValidCourse() {
        Course course = new Course("SWE431", 30);
        Student student = new Student("2024001", true);

        EnrollmentResult result = course.enrollStudent(student);

        assertEquals(EnrollmentResult.ENROLLED, result);
        assertEquals("2024001", student.getStudentId());
        assertEquals(1, course.getEnrolledCount());
    }

    // Test 2: Boundary input (parameterized)
    // 6 digits is one below the limit, 7 is exactly on it, 8 is one above it.
    @ParameterizedTest
    @CsvSource({
            "202400,   false",
            "2024001,  true",
            "20240011, false"
    })
    void shouldAcceptOnlyExactlySevenDigitStudentIds(String studentId, boolean expected) {
        assertEquals(expected, Student.isValidStudentId(studentId));
    }

    // Test 3: Invalid input (exception)
    // An ID with a letter is rejected, so the student is never created or enrolled.
    @Test
    void shouldRejectStudentWithInvalidId() {
        Course course = new Course("SWE431", 30);

        assertThrows(IllegalArgumentException.class, () -> new Student("20240A1", true));
        assertEquals(0, course.getEnrolledCount());
    }

    // Test 4: Invalid course code (exception)
    // "SWE43" has only 2 digits, so the course cannot be created.
    @Test
    void shouldRejectCourseWithInvalidCode() {
        assertThrows(IllegalArgumentException.class, () -> new Course("SWE43", 30));
    }
}
