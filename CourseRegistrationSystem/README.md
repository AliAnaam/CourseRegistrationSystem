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