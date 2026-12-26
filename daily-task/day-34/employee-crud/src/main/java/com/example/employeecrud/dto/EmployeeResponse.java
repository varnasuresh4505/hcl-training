package com.example.employeecrud.dto;

import java.math.BigDecimal;

public record EmployeeResponse(
        Long id,
        String name,
        String email,
        String department,
        BigDecimal salary
) {
}
