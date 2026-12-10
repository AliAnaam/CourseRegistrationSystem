## Member 2 – Student Eligibility and Prerequisite Validation

### Implementation
- Implemented student eligibility verification logic before course enrollment in `Course.java` (and `Student.java`).
- Enforced prerequisite validation rules to ensure students meet all required prior coursework before registering.
- Handled edge cases for missing, incomplete, or invalid prerequisite records and ineligible student statuses.

### Test Design

| Test scenario | Expected result |
|---|---|
| Eligible student with all prerequisites met | Enrollment request accepted |
| Student missing one or more prerequisites | Enrollment request rejected |
| Course with no prerequisites | Any eligible student can enroll |
| Ineligible student status (e.g., academic hold / inactive) | Enrollment request rejected |
| Null or invalid student/course input | Request rejected / handled safely |

### Contribution
- Implemented eligibility and prerequisite validation logic and pushed changes via the `eligibility` branch.
- Developed comprehensive JUnit 5 unit test cases in `EligibilityAndPrerequisitesTest.java` to verify all validation rules and boundary conditions.
- ## Member 3 – Testing, Capacity, and Control Flow Analysis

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

## Member 5 – Waitlist and Promotion

### Implementation
- Waitlist registration for full courses.
- Prevention of duplicate waitlist entries.
- Automatic student promotion using FIFO (First In, First Out).

### Test Design

| Test scenario | Expected result |
|---|---|
| Full course | Student joins the waitlist |
| Duplicate request | Request rejected |
| Available seats | Waitlist request rejected |
| Ineligible student | Request rejected |
| Student withdrawal | First waiting student promoted |
| Multiple waiting students | FIFO order maintained |
| Empty waitlist | No promotion occurs |

### Contribution
Implemented waitlist and promotion functionality in `Course.java` and seven JUnit tests in `WaitlistTest.java`.

Final integration depends on Member 4's withdrawal implementation.
