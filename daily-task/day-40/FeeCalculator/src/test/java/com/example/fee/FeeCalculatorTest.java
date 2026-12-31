package com.example.fee;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.Arguments;

import java.math.BigDecimal;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class FeeCalculatorTest {

    private FeeCalculator calculator;

    @BeforeAll
    static void beforeAllTests() {
        System.out.println("Starting FeeCalculator tests");
    }

    @BeforeEach
    void setUp() {
        calculator = new FeeCalculator();
    }

    @AfterEach
    void tearDown() {
        calculator = null;
    }

    @Test
    @DisplayName("Calculates the fee with zero discount")
    void shouldCalculateFeeWithZeroDiscount() {
        // Arrange
        BigDecimal baseFee = new BigDecimal("10000");
        BigDecimal discount = BigDecimal.ZERO;
        // Act
        BigDecimal actual = calculator.calculateFinalFee(baseFee, discount);
        // Assert
        assertEquals(new BigDecimal("10000.00"), actual);
    }

    @Test
    @DisplayName("Applies a 50 percent scholarship discount")
    void shouldApplyFiftyPercentDiscount() {
        // Arrange
        BigDecimal baseFee = new BigDecimal("10000");
        // Act
        BigDecimal actual = calculator.calculateFinalFee(baseFee, new BigDecimal("50"));
        // Assert
        assertEquals(new BigDecimal("5000.00"), actual);
    }

    @Test
    @DisplayName("Returns zero fee for a 100 percent discount")
    void shouldReturnZeroForFullDiscount() {
        // Arrange
        BigDecimal baseFee = new BigDecimal("10000");
        // Act
        BigDecimal actual = calculator.calculateFinalFee(baseFee, new BigDecimal("100"));
        // Assert
        assertEquals(new BigDecimal("0.00"), actual);
    }

    @Test
    @DisplayName("Verifies multiple calculations using assertAll")
    void shouldVerifyMultipleCalculations() {
        // Arrange
        BigDecimal baseFee = new BigDecimal("12000");
        // Act
        BigDecimal noDiscount = calculator.calculateFinalFee(baseFee, BigDecimal.ZERO);
        BigDecimal quarterDiscount = calculator.calculateFinalFee(baseFee, new BigDecimal("25"));
        BigDecimal halfDiscount = calculator.calculateFinalFee(baseFee, new BigDecimal("50"));
        // Assert
        assertAll(
                () -> assertEquals(new BigDecimal("12000.00"), noDiscount),
                () -> assertEquals(new BigDecimal("9000.00"), quarterDiscount),
                () -> assertEquals(new BigDecimal("6000.00"), halfDiscount)
        );
    }

    @Test
    @DisplayName("Rejects a negative base fee")
    void shouldThrowForNegativeBaseFee() {
        // Arrange
        BigDecimal baseFee = new BigDecimal("-1");
        // Act and Assert
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateFinalFee(baseFee, new BigDecimal("10")));
    }

    @Test
    @DisplayName("Rejects a negative discount")
    void shouldThrowForNegativeDiscount() {
        // Arrange
        BigDecimal discount = new BigDecimal("-1");
        // Act and Assert
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateFinalFee(new BigDecimal("1000"), discount));
    }

    @Test
    @DisplayName("Rejects a discount greater than 100 percent")
    void shouldThrowForDiscountAboveOneHundred() {
        // Arrange
        BigDecimal discount = new BigDecimal("100.01");
        // Act and Assert
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateFinalFee(new BigDecimal("1000"), discount));
    }

    @Test
    @DisplayName("Rejects null arguments")
    void shouldThrowForNullArguments() {
        // Arrange, Act and Assert
        assertAll(
                () -> assertThrows(IllegalArgumentException.class,
                        () -> calculator.calculateFinalFee(null, new BigDecimal("10"))),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> calculator.calculateFinalFee(new BigDecimal("1000"), null))
        );
    }

    @ParameterizedTest(name = "{index}: base fee {0}, discount {1}% -> {2}")
    @CsvSource({
            "10000, 0, 10000.00",
            "10000, 10, 9000.00",
            "10000, 20, 8000.00",
            "10000, 25, 7500.00",
            "10000, 50, 5000.00",
            "10000, 75, 2500.00",
            "10000, 90, 1000.00",
            "10000, 100, 0.00",
            "2500, 10, 2250.00",
            "999.99, 10, 899.99"
    })
    @DisplayName("Calculates fees for at least eight input combinations")
    void shouldCalculateFeeForCsvCases(String base, String rate, String expected) {
        // Arrange
        BigDecimal baseFee = new BigDecimal(base);
        BigDecimal discountRate = new BigDecimal(rate);
        // Act
        BigDecimal actual = calculator.calculateFinalFee(baseFee, discountRate);
        // Assert
        assertEquals(new BigDecimal(expected), actual);
    }

    @ParameterizedTest(name = "{index}: rejects base fee {0}, discount {1}")
    @MethodSource("invalidInputs")
    @DisplayName("Rejects invalid values supplied by MethodSource")
    void shouldRejectInvalidInputs(BigDecimal baseFee, BigDecimal discountRate) {
        // Arrange is provided by the method source.
        // Act and Assert
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateFinalFee(baseFee, discountRate));
    }

    static Stream<Arguments> invalidInputs() {
        return Stream.of(
                Arguments.of(new BigDecimal("-10"), new BigDecimal("10")),
                Arguments.of(new BigDecimal("1000"), new BigDecimal("-0.01")),
                Arguments.of(new BigDecimal("1000"), new BigDecimal("100.01")),
                Arguments.of(null, new BigDecimal("10")),
                Arguments.of(new BigDecimal("1000"), null)
        );
    }

    @Test
    @DisplayName("Rounds the final fee to two decimal places")
    void shouldReturnTwoDecimalPlaces() {
        // Arrange
        BigDecimal baseFee = new BigDecimal("999.99");
        // Act
        BigDecimal actual = calculator.calculateFinalFee(baseFee, new BigDecimal("10"));
        // Assert
        assertAll(
                () -> assertEquals(new BigDecimal("899.99"), actual),
                () -> assertEquals(2, actual.scale())
        );
    }
}
