# Day 40 – JUnit 5

## Objective

Implement unit tests using JUnit 5 for a `FeeCalculator` class. The objective is to verify normal fee calculations, boundary conditions, and exception handling using different JUnit 5 testing features.

## Project Structure

```text
FeeCalculator/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/example/fee/
│   │           └── FeeCalculator.java
│   └── test/
│       └── java/
│           └── com/example/fee/
│               └── FeeCalculatorTest.java
├── pom.xml
└── README.md
```

## FeeCalculator Implementation

The `FeeCalculator` calculates the final student fee based on the base fee and discount percentage.

**Formula:**

Final Fee = Base Fee - (Base Fee × Discount Percentage / 100)

### Business Rules

- A valid base fee must not be negative.
- Discount percentage must be between 0 and 100.
- A 0% discount returns the full fee.
- A 50% discount reduces the fee by half.
- A 100% discount makes the final fee zero.
- Invalid inputs throw `IllegalArgumentException`.

## JUnit 5 Concepts Covered

| Concept | Purpose |
|---|---|
| `@Test` | Defines individual test methods |
| `assertEquals()` | Compares expected and actual results |
| `assertThrows()` | Verifies exception handling |
| `assertAll()` | Executes multiple assertions together |
| `@BeforeAll` | Runs setup once before all tests |
| `@BeforeEach` | Runs setup before every test |
| `@AfterEach` | Runs cleanup after every test |
| `@DisplayName` | Provides readable test names |
| `@ParameterizedTest` | Executes a test with multiple inputs |
| `@CsvSource` | Supplies multiple test cases |
| `@MethodSource` | Supplies test data through a Java method |

## Test Scenarios

### 1. Normal Test Cases

- Calculate the fee without a discount.
- Calculate the fee with a 20% discount.
- Calculate the fee with a 50% scholarship discount.

### 2. Boundary Test Cases

- Zero base fee.
- Zero discount.
- 100% discount.
- Minimum valid discount.
- Maximum valid discount.

### 3. Exception Test Cases

- Negative base fee.
- Negative discount percentage.
- Discount percentage greater than 100.

### 4. Parameterized Tests

Parameterized tests are used to verify multiple fee calculation scenarios without writing separate test methods for each input.

- `@CsvSource` covers 10 calculation cases.
- `@MethodSource` supplies 5 invalid-input cases.


## Conclusion

Successfully implemented unit tests for the `FeeCalculator` using JUnit 5. Practised assertions, lifecycle annotations, parameterized testing, and exception testing to improve code reliability and test coverage.

