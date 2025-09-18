# UnitTesting

A simple Java project demonstrating unit testing using JUnit and logging with Log4j2.

## Project Structure

```
src/
  main/
    java/
      Calculator.java
      iCalculator.java
    resources/
      log4j2.xml
  test/
    java/
      CalculatorTest.java
    resources/
```

## Features

- Calculator implementation with basic arithmetic operations.
- Unit tests for Calculator using JUnit 5.
- Logging configured via Log4j2.

## Getting Started

### Prerequisites

- Java 8 or higher
- Gradle or Maven (for build and dependency management)
- JUnit 5

### Running Tests

To run the tests using Gradle:

```sh
./gradlew clean test jacocoTestReport
```

### Logging

Logging is configured via `src/main/resources/log4j2.xml`.

## Author

- Satish

## License

This project is licensed under the MIT License.