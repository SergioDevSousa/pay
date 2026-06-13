package com.salary.pay.adapters.in.web.response;

import com.salary.pay.domain.model.Employee;
import java.math.BigDecimal;

public class EmployeeResponse {
    private final String cpf;
    private final BigDecimal salary;

    public EmployeeResponse(String cpf, BigDecimal salary) {
        this.cpf = cpf;
        this.salary = salary;
    }

    public static EmployeeResponse fromDomain(Employee employee) {
        return new EmployeeResponse(employee.getCpf(), employee.getSalary());
    }

    public String getCpf() {
        return cpf;
    }

    public BigDecimal getSalary() {
        return salary;
    }
}
