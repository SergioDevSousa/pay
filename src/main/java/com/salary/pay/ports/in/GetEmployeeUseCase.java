package com.salary.pay.ports.in;

import com.salary.pay.domain.model.Employee;
import java.util.Optional;

public interface GetEmployeeUseCase {
    Optional<Employee> getEmployee(String cpf);
}
