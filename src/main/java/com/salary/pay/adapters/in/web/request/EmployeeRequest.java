package com.salary.pay.adapters.in.web.request;

import java.math.BigDecimal;

public class EmployeeRequest {
    private String cpf;
    private BigDecimal salary;

    public EmployeeRequest() {}

    public EmployeeRequest(String cpf, BigDecimal salary) {
        this.cpf = cpf;
        this.salary = salary;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }
}
