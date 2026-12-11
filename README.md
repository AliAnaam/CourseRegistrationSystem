# Course Registration System – Software Testing Project

## 1. Project Overview

This project is a Java-based Course Registration System developed to demonstrate software testing techniques using JUnit 5.

The system supports student enrollment, course capacity management, prerequisite validation, waitlists, and course withdrawal.
Members:

youssuf alshafai
220513079

Ali ISHWAYIL 
220513018

HALİT ELŞELMANİ
220513835

Ali Fuad Ali Qaid Anaam
230513016


Khairat Joulak
230513449

## 2. Technologies Used

- Java 17
- JUnit 5
- Maven
- IntelliJ IDEA
- JaCoCo (test coverage reporting)

## 3. Project Structure

- `src/main/java`: Application source code.
- `src/test/java`: JUnit test classes.
- `pom.xml`: Maven dependencies and build configuration.

## 4. Prerequisites

Install the following:

- JDK 17 or later
- Apache Maven (or IntelliJ IDEA with Maven support)

## 5. Running the Tests

Open a terminal in the project root directory (the directory containing `pom.xml`).

Run the complete JUnit test suite:

```bash
mvn clean test
```

## 6. Generating the Coverage Report

Run:

```bash
mvn clean test jacoco:report
```

After execution, open:

`target/site/jacoco/index.html`

in a web browser to view the coverage report.

## 7. Regression Testing

The `shouldRejectDuplicateEnrollment()` test in `CapacityTest.java` was used as a regression test. It failed when an intentional defect was introduced and passed after the defect was corrected.

## 8. Expected Test Results

The final test suite previously executed with 33 successful test invocations and no failures.
