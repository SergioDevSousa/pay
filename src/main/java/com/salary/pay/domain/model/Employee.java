package com.salary.pay.domain.model;

import java.math.BigDecimal;

public class Employee {
    private final String cpf;
    private final BigDecimal salary;

    public Employee(String cpf, BigDecimal salary) {
        validateCpf(cpf);
        validateSalary(salary);
        this.cpf = cleanCpf(cpf);
        this.salary = salary;
    }

    public String getCpf() {
        return cpf;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    private void validateSalary(BigDecimal salary) {
        if (salary == null || salary.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Salary must be non-null and greater than or equal to zero");
        }
    }

    private void validateCpf(String cpf) {
        if (cpf == null) {
            throw new IllegalArgumentException("CPF cannot be null");
        }
        String cleaned = cleanCpf(cpf);
        if (cleaned.length() != 11 || !cleaned.matches("\\d{11}")) {
            throw new IllegalArgumentException("CPF must contain exactly 11 numeric digits");
        }
        if (isCommonCpfPattern(cleaned) || !isValidCpfDigits(cleaned)) {
            throw new IllegalArgumentException("Invalid CPF");
        }
    }

    private String cleanCpf(String cpf) {
        return cpf.replaceAll("\\D", "");
    }

    private boolean isCommonCpfPattern(String cpf) {
        return cpf.matches("^(\\d)\\1{10}$"); // Example: 11111111111
    }

    private boolean isValidCpfDigits(String cpf) {
        try {
            int d1 = 0, d2 = 0;
            for (int i = 0; i < 9; i++) {
                int digit = Character.getNumericValue(cpf.charAt(i));
                d1 += digit * (10 - i);
                d2 += digit * (11 - i);
            }
            d1 = 11 - (d1 % 11);
            if (d1 >= 10) d1 = 0;
            
            d2 += d1 * 2;
            d2 = 11 - (d2 % 11);
            if (d2 >= 10) d2 = 0;

            return Character.getNumericValue(cpf.charAt(9)) == d1 
                    && Character.getNumericValue(cpf.charAt(10)) == d2;
        } catch (Exception e) {
            return false;
        }
    }
}
