package com.university;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class CourseWithdrawalTest {

    private Course course;

    @BeforeEach
    void setup() {
        course = new Course("SWE301", 3);
    }

    // Test 1: Valid Input & System State Verification
    // Verifies that withdrawing an enrolled student removes them from the course and decrements the enrolled count.
    @Test
    @DisplayName("1. Valid Withdrawal: Should remove enrolled student and decrement count")
    void shouldWithdrawEnrolledStudentAndUpdateState() {
        assertEquals(EnrollmentResult.ENROLLED, course.enrollStudent("2024010"));
        assertEquals(1, course.getEnrolledCount());

        boolean result = course.withdrawStudent("2024010");

        assertTrue(result);
        assertFalse(course.isEnrolled("2024010"));
        assertEquals(0, course.getEnrolledCount());
    }

    // Test 2: System State & Integration with Waitlist Promotion (FIFO)
    // Verifies that when a student withdraws from a full course, the first waitlisted student is automatically promoted.
    @Test
    @DisplayName("2. Waitlist Promotion: Should promote first waitlisted student (FIFO) upon withdrawal")
    void shouldPromoteFirstStudentFromWaitlistOnWithdrawal() {
        Course smallCourse = new Course("SWE401", 1);
        assertEquals(EnrollmentResult.ENROLLED, smallCourse.enrollStudent("2024010"));

        Student s2 = new Student("2024011", true);
        Student s3 = new Student("2024012", true);
        assertTrue(smallCourse.joinWaitlist(s2));
        assertTrue(smallCourse.joinWaitlist(s3));

        boolean result = smallCourse.withdrawStudent("2024010");

        assertTrue(result);
        assertFalse(smallCourse.isEnrolled("2024010"));
        assertTrue(smallCourse.isEnrolled("2024011"));
        assertFalse(smallCourse.isEnrolled("2024012"));
        assertEquals(1, smallCourse.getEnrolledCount());
        assertEquals(1, smallCourse.getWaitlistCount());
    }

    // Test 3: Invalid & Boundary Inputs (Parameterized Test)
    // Verifies that attempting to withdraw an unenrolled, empty, or blank student ID returns false without altering state.
    @ParameterizedTest(name = "Invalid/Boundary Student ID: \"{0}\"")
    @ValueSource(strings = {"9999999", "", "   "})
    @DisplayName("3. Invalid & Boundary Inputs: Should return false for unenrolled or blank student IDs")
    void shouldReturnFalseForUnenrolledOrBlankStudentId(String studentId) {
        assertEquals(EnrollmentResult.ENROLLED, course.enrollStudent("2024010"));

        boolean result = course.withdrawStudent(studentId);

        assertFalse(result);
        assertEquals(1, course.getEnrolledCount());
        assertTrue(course.isEnrolled("2024010"));
    }

    // Test 4: Exception Assertion
    // Verifies that creating a course with a negative capacity throws an IllegalArgumentException.
    @Test
    @DisplayName("4. Exception Assertion: Should throw IllegalArgumentException for negative course capacity")
    void shouldThrowExceptionWhenCourseCapacityIsNegative() {
        assertThrows(IllegalArgumentException.class, () -> new Course("SWE301", -1));
    }

    // Test 5: Regression Test
    // Defect scenario: If withdrawStudent fails to remove the student from enrolledStudents, a second withdrawal would succeed.
    // Expected after fix: First withdrawal succeeds (true), second withdrawal of the same student is rejected (false).
    @Test
    @DisplayName("5. Regression Test: Should reject duplicate withdrawal of the same student")
    void regressionShouldRejectDuplicateWithdrawal() {
        assertEquals(EnrollmentResult.ENROLLED, course.enrollStudent("2024010"));

        assertTrue(course.withdrawStudent("2024010"));
        assertFalse(course.withdrawStudent("2024010"));
        assertEquals(0, course.getEnrolledCount());
    }
}
