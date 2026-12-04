package com.university;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CapacityTest {

    @Test
    void shouldEnrollStudentWhenSeatsAreAvailable() {

        Course course = new Course("SWE201", 30);

        EnrollmentResult result =
                course.enrollStudent("2024001");

        assertEquals(EnrollmentResult.ENROLLED, result);
        assertEquals(1, course.getEnrolledCount());
    }

    @Test
    void shouldRejectEnrollmentWhenCourseIsFull() {

        Course course = new Course("SWE201", 2);

        course.enrollStudent("2024001");
        course.enrollStudent("2024002");

        EnrollmentResult result =
                course.enrollStudent("2024003");

        assertEquals(EnrollmentResult.COURSE_FULL, result);
        assertEquals(2, course.getEnrolledCount());
    }

    @Test
    void shouldRejectDuplicateEnrollment() {

        Course course = new Course("SWE201", 30);

        course.enrollStudent("2024001");

        EnrollmentResult result =
                course.enrollStudent("2024001");

        assertEquals(
                EnrollmentResult.ALREADY_ENROLLED,
                result
        );

        assertEquals(1, course.getEnrolledCount());
    }

    @Test
    void shouldEnrollWhenExactlyOneSeatRemains() {

        Course course = new Course("SWE201", 3);

        course.enrollStudent("2024001");
        course.enrollStudent("2024002");

        EnrollmentResult result =
                course.enrollStudent("2024003");

        assertEquals(EnrollmentResult.ENROLLED, result);
        assertEquals(3, course.getEnrolledCount());
    }

    @Test
    void shouldRejectEnrollmentWhenCapacityIsZero() {

        Course course = new Course("SWE201", 0);

        EnrollmentResult result =
                course.enrollStudent("2024001");

        assertEquals(EnrollmentResult.COURSE_FULL, result);
        assertEquals(0, course.getEnrolledCount());
    }

    @Test
    void shouldAllowDifferentStudentsToEnroll() {

        Course course = new Course("SWE201", 30);

        EnrollmentResult first =
                course.enrollStudent("2024001");

        EnrollmentResult second =
                course.enrollStudent("2024002");

        assertEquals(EnrollmentResult.ENROLLED, first);
        assertEquals(EnrollmentResult.ENROLLED, second);

        assertEquals(2, course.getEnrolledCount());
    }
}
