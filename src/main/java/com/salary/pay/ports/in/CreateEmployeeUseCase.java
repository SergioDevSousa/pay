package com.salary.pay.ports.in;

import java.math.BigDecimal;

public interface CreateEmployeeUseCase {
    void createEmployee(String cpf, BigDecimal salary);
}
