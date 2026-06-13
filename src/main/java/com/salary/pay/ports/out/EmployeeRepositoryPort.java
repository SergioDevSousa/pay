package com.salary.pay.ports.out;

import com.salary.pay.domain.model.Employee;
import java.util.Optional;

public interface EmployeeRepositoryPort {
    void save(Employee employee);
    Optional<Employee> findByCpf(String cpf);
}
