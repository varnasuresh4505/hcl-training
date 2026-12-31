package com.example.fee;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class FeeCalculator {

    public BigDecimal calculateFinalFee(BigDecimal baseFee, BigDecimal discountRate) {
        if (baseFee == null) {
            throw new IllegalArgumentException("Base fee must not be null");
        }
        if (discountRate == null) {
            throw new IllegalArgumentException("Discount rate must not be null");
        }
        if (baseFee.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Base fee must not be negative");
        }
        if (discountRate.compareTo(BigDecimal.ZERO) < 0
                || discountRate.compareTo(new BigDecimal("100")) > 0) {
            throw new IllegalArgumentException("Discount rate must be between 0 and 100");
        }

        BigDecimal discountAmount = baseFee.multiply(discountRate)
                .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
        return baseFee.subtract(discountAmount).setScale(2, RoundingMode.HALF_UP);
    }
}
