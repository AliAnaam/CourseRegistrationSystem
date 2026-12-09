## Member 3 – Testing, Capacity, and Control Flow Analysis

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
