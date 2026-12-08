package com.university;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class WaitlistTest {

    @Test
    void shouldJoinWaitlistWhenCourseIsFull() {
        Course course = new Course("SWE201", 1);
        course.enrollStudent("2024001");

        Student student = new Student("2024002", true);

        assertTrue(course.joinWaitlist(student));
        assertTrue(course.isWaitlisted("2024002"));
        assertEquals(1, course.getWaitlistCount());
        assertEquals(1, course.getEnrolledCount());
    }

    @Test
    void shouldRejectDuplicateWaitlistEntry() {
        Course course = new Course("SWE201", 1);
        course.enrollStudent("2024001");

        Student student = new Student("2024002", true);

        assertTrue(course.joinWaitlist(student));
        assertFalse(course.joinWaitlist(student));
        assertEquals(1, course.getWaitlistCount());
    }

    @Test
    void shouldRejectWaitlistWhenSeatIsAvailable() {
        Course course = new Course("SWE201", 2);

        Student student = new Student("2024001", true);

        assertFalse(course.joinWaitlist(student));
        assertEquals(0, course.getWaitlistCount());
    }

    @Test
    void shouldRejectIneligibleStudent() {
        Course course = new Course("SWE201", 1);
        course.enrollStudent("2024001");

        Student student = new Student("2024002", false);

        assertFalse(course.joinWaitlist(student));
        assertEquals(0, course.getWaitlistCount());
    }

        @Test
    void shouldPromoteStudentAfterWithdrawal() {
        Course course = new Course("SWE201", 1);
        course.enrollStudent("2024001");

        course.joinWaitlist(new Student("2024002", true));

        assertTrue(course.withdrawStudent("2024001"));

        assertFalse(course.isEnrolled("2024001"));
        assertTrue(course.isEnrolled("2024002"));
        assertFalse(course.isWaitlisted("2024002"));
        assertEquals(0, course.getWaitlistCount());
        assertEquals(1, course.getEnrolledCount());
    }

        @Test
    void shouldPromoteStudentsInFIFOOrder() {
        Course course = new Course("SWE201", 1);
        course.enrollStudent("2024001");

        course.joinWaitlist(new Student("2024002", true));
        course.joinWaitlist(new Student("2024003", true));

        assertTrue(course.withdrawStudent("2024001"));

        assertTrue(course.isEnrolled("2024002"));
        assertFalse(course.isWaitlisted("2024002"));
        assertTrue(course.isWaitlisted("2024003"));
        assertEquals(1, course.getWaitlistCount());

        assertTrue(course.withdrawStudent("2024002"));

        assertTrue(course.isEnrolled("2024003"));
        assertEquals(0, course.getWaitlistCount());
        assertEquals(1, course.getEnrolledCount());
    }

        @Test
    void shouldHandleWithdrawalWithEmptyWaitlist() {
        Course course = new Course("SWE201", 1);
        course.enrollStudent("2024001");

        assertTrue(course.withdrawStudent("2024001"));

        assertEquals(0, course.getEnrolledCount());
        assertEquals(0, course.getWaitlistCount());
        assertFalse(course.isFull());
    }


    @Test
    void shouldRejectNullStudent() {
        Course course = new Course("SWE201", 1);
        course.enrollStudent("2024001");

        assertFalse(course.joinWaitlist(null));
        assertEquals(0, course.getWaitlistCount());
    }

    @Test
    void shouldRejectStudentWithMissingPrerequisites() {
        Course course = new Course("SWE301", 1);
        course.addPrerequisite("SWE201");
        course.enrollStudent("2024001");

        Student student = new Student("2024002", true);

        assertFalse(course.joinWaitlist(student));
        assertEquals(0, course.getWaitlistCount());
    }

    @Test
    void shouldRejectStudentAlreadyEnrolled() {
        Course course = new Course("SWE201", 2);
        course.enrollStudent("2024001");

        Student student = new Student("2024001", true);

        assertFalse(course.joinWaitlist(student));
        assertEquals(0, course.getWaitlistCount());
    }

}