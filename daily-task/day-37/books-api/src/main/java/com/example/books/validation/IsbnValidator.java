package com.example.books.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class IsbnValidator implements ConstraintValidator<ValidIsbn, String> {

    @Override
    public boolean isValid(String isbn, ConstraintValidatorContext context) {

        if (isbn == null || isbn.isBlank()) {
            return true;
        }

        String value = isbn.replace("-", "").replace(" ", "");

        if (value.length() == 10) {
            return isValidIsbn10(value);
        }

        if (value.length() == 13) {
            return isValidIsbn13(value);
        }

        return false;
    }

    private boolean isValidIsbn10(String isbn) {
        int sum = 0;

        for (int i = 0; i < 10; i++) {
            char ch = isbn.charAt(i);

            int digit;
            if (i == 9 && (ch == 'X' || ch == 'x')) {
                digit = 10;
            } else if (Character.isDigit(ch)) {
                digit = ch - '0';
            } else {
                return false;
            }

            sum += digit * (10 - i);
        }

        return sum % 11 == 0;
    }

    private boolean isValidIsbn13(String isbn) {
        int sum = 0;

        for (int i = 0; i < 13; i++) {
            char ch = isbn.charAt(i);

            if (!Character.isDigit(ch)) {
                return false;
            }

            int digit = ch - '0';
            sum += (i % 2 == 0) ? digit : digit * 3;
        }

        return sum % 10 == 0;
    }
}