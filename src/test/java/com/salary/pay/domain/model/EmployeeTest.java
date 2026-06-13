package com.salary.pay.domain.model;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class EmployeeTest {

    @Test
    void shouldCreateEmployeeWithValidCpfAndSalary() {
        // 52998224725 is a valid CPF
        Employee employee = new Employee("529.982.247-25", new BigDecimal("5000.00"));
        assertEquals("52998224725", employee.getCpf());
        assertEquals(new BigDecimal("5000.00"), employee.getSalary());
    }

    @Test
    void shouldThrowExceptionWhenCpfIsInvalid() {
        assertThrows(IllegalArgumentException.class, () -> 
            new Employee("111.111.111-11", new BigDecimal("5000.00"))
        );
        assertThrows(IllegalArgumentException.class, () -> 
            new Employee("123", new BigDecimal("5000.00"))
        );
        assertThrows(IllegalArgumentException.class, () -> 
            new Employee(null, new BigDecimal("5000.00"))
        );
    }

    @Test
    void shouldThrowExceptionWhenSalaryIsNegative() {
        assertThrows(IllegalArgumentException.class, () -> 
            new Employee("529.982.247-25", new BigDecimal("-100.00"))
        );
    }
}
