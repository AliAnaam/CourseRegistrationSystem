## Member 1 – Core Domain Models and Enrollment Foundation (HALİT ELŞELMANİ 220513835)

### Implementation

- Designed and implemented the core domain entities (`Student.java`, `Course.java`, and registration/enrollment state management).
- Enforced core invariant validation in the `Student` constructor (such as rejecting null or blank student IDs) and structured course attributes (capacity, prerequisites, enrolled students, and waitlist).
- Established the foundational enrollment flow and shared data structures used across eligibility checks, capacity limits, waitlist handling, and withdrawal operations.

### Test Design

| Test scenario                                  | Expected result                                               |
| ---------------------------------------------- | ------------------------------------------------------------- |
| Valid student and course initialization        | Object created with expected initial state                    |
| Null or blank student ID / invalid core fields | Constructor rejects invalid input with exception              |
| Initial course state before registrations      | Seats available, empty enrolled list, empty waitlist          |
| Basic enrollment state transition              | Student added to enrolled list and available capacity updated |

### Contribution

- Built the foundational domain models (`Student` and `Course`) and core registration structure supporting the rest of the team's features.
- Provided validated entity invariants that downstream components and test suites (such as `CFG` feasibility analysis and enrollment/waitlist tests) rely upon.

---

## Member 2 – Student Eligibility and Prerequisite Validation (youssuf alshafai 220513079)

### Implementation

- Implemented student eligibility verification logic before course enrollment in `Course.java` (and `Student.java`).
- Enforced prerequisite validation rules to ensure students meet all required prior coursework before registering.
- Handled edge cases for missing, incomplete, or invalid prerequisite records and ineligible student statuses.

### Test Design

| Test scenario                                              | Expected result                   |
| ---------------------------------------------------------- | --------------------------------- |
| Eligible student with all prerequisites met                | Enrollment request accepted       |
| Student missing one or more prerequisites                  | Enrollment request rejected       |
| Course with no prerequisites                               | Any eligible student can enroll   |
| Ineligible student status (e.g., academic hold / inactive) | Enrollment request rejected       |
| Null or invalid student/course input                       | Request rejected / handled safely |

### Contribution

- Implemented eligibility and prerequisite validation logic and pushed changes via the `eligibility` branch.
- Developed comprehensive JUnit 5 unit test cases in `EligibilityAndPrerequisitesTest.java` to verify all validation rules and boundary conditions.
- ## Member 3 – Testing, Capacity, and Control Flow Analysis (Ali Fuad Ali Qaid Anaam 230513016)

- Developed JUnit 5 test cases for course capacity management and duplicate student enrollment in `CapacityTest.java`.
- Tested successful enrollment, course capacity limits, and attempts to enroll the same student more than once.
- Implemented additional waitlist validation tests in `WaitlistTest.java`, including:
  - `shouldRejectNullStudent()`
  - `shouldRejectStudentWithMissingPrerequisites()`
  - `shouldRejectStudentAlreadyEnrolled()`
- Designed and performed regression testing using `shouldRejectDuplicateEnrollment()` to verify that duplicate enrollment is correctly rejected.
- Demonstrated the regression test by temporarily introducing a defect in the duplicate-enrollment logic, confirming that the test failed, restoring the correct implementation, and confirming that the same test passed.
- Analyzed the `joinWaitlist(Student student)` method and prepared its Control Flow Graph (CFG).
- Identified the independent execution paths and mapped feasible paths to the corresponding JUnit test cases.
- Explained why the null and blank student-ID paths are infeasible through the normal public API because of the validation performed by the `Student` constructor.
- Generated and reviewed the JaCoCo test coverage report to evaluate instruction and branch coverage.

## Member 4 – Course Withdrawal and Seat Reallocation (Ali ISHWAYIL 220513018)

### Implementation

- Implemented course drop/withdrawal functionality in `Course.java` (and related registration logic) so enrolled students can withdraw from a course.
- Freed occupied seat capacity upon student withdrawal and coordinated seat reallocation with the waitlist promotion mechanism.
- Handled edge cases such as withdrawing a student who is not enrolled, withdrawing from a course with an empty waitlist, or null/invalid inputs.

### Test Design

| Test scenario                                         | Expected result                                               |
| ----------------------------------------------------- | ------------------------------------------------------------- |
| Enrolled student withdraws when waitlist is empty     | Student removed and available seat count increases            |
| Enrolled student withdraws when waitlist has students | Seat freed and first student in FIFO waitlist is promoted     |
| Non-enrolled student attempts withdrawal              | Request rejected / state remains unchanged                    |
| Null student or invalid withdrawal request            | Handled safely without corrupting course state                |
| Integration with waitlist promotion (`Member 5`)      | Promoted student moves from waitlist to enrolled list cleanly |

### Contribution

- Implemented student withdrawal and seat-release behavior required for full end-to-end integration with Member 5's waitlist promotion logic.
- Added unit/integration test cases covering withdrawal scenarios and seat state transitions.

## Member 5 – Waitlist and Promotion (Khairat Joulak 230513449)

### Implementation

- Waitlist registration for full courses.
- Prevention of duplicate waitlist entries.
- Automatic student promotion using FIFO (First In, First Out).

### Test Design

| Test scenario             | Expected result                |
| ------------------------- | ------------------------------ |
| Full course               | Student joins the waitlist     |
| Duplicate request         | Request rejected               |
| Available seats           | Waitlist request rejected      |
| Ineligible student        | Request rejected               |
| Student withdrawal        | First waiting student promoted |
| Multiple waiting students | FIFO order maintained          |
| Empty waitlist            | No promotion occurs            |

### Contribution

Implemented waitlist and promotion functionality in `Course.java` and seven JUnit tests in `WaitlistTest.java`.

Final integration depends on Member 4's withdrawal implementation.
