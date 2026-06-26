# QCalc - Calculator Testing Project

QCalc is a Java-based calculator application developed using Gradle. This project demonstrates unit testing using **JUnit 5** for both standard and scientific calculator operations.

## Project Structure

```
QCalc
│
├── app
│   ├── src
│   │   ├── main
│   │   │   └── java
│   │   │       └── com/crio/qcalc
│   │   │           ├── StandardCalculator.java
│   │   │           └── ScientificCalculator.java
│   │   │
│   │   └── test
│   │       └── java
│   │           └── com/crio/qcalc
│   │               ├── StandardCalculatorTest.java
│   │               └── ScientificCalculatorTest.java
│
├── gradle
├── gradlew
├── gradlew.bat
├── settings.gradle
└── README.md
```

---

## Features

### Standard Calculator
- Addition
- Subtraction

### Scientific Calculator
- Square
- Cube
- Power
- Square Root
- Integer Modulo
- Double Modulo

---

## Test Coverage

### StandardCalculatorTest

Location:

```
app/src/test/java/com/crio/qcalc/StandardCalculatorTest.java
```

Tests Included:

- Addition of two integers
- Subtraction of two integers

---

### ScientificCalculatorTest

Location:

```
app/src/test/java/com/crio/qcalc/ScientificCalculatorTest.java
```

Tests Included:

- Square of a number
- Cube of a number
- Power function
- Square root
- Integer modulo
- Double modulo

---

## Technologies Used

- Java
- Gradle
- JUnit 5

---

## Running the Tests

Clone the repository:

```bash
git clone <repository-url>
```

Move into the project directory:

```bash
cd QCalc
```

Run all tests:

### Windows

```bash
gradlew test
```

### Linux / macOS

```bash
./gradlew test
```

---

## Test Summary

| Calculator | Operations Tested |
|------------|-------------------|
| Standard Calculator | Addition, Subtraction |
| Scientific Calculator | Square, Cube, Power, Square Root, Integer Modulo, Double Modulo |

---

## Future Improvements

- Multiplication
- Division
- Factorial
- Trigonometric Functions
- Logarithmic Functions
- Negative input validation
- Exception handling tests
- Parameterized tests
- Code coverage using JaCoCo

---

## Author

**Tejaswini Sruthi**

**GitHub: https://github.com/TejaswiniSruthi**
