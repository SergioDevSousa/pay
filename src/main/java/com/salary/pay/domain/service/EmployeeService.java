package com.salary.pay.domain.service;

import com.salary.pay.domain.model.Employee;
import com.salary.pay.ports.in.CreateEmployeeUseCase;
import com.salary.pay.ports.in.GetEmployeeUseCase;
import com.salary.pay.ports.out.EmployeeRepositoryPort;

import java.math.BigDecimal;
import java.util.Optional;

public class EmployeeService implements CreateEmployeeUseCase, GetEmployeeUseCase {

    private final EmployeeRepositoryPort employeeRepositoryPort;

    public EmployeeService(EmployeeRepositoryPort employeeRepositoryPort) {
        this.employeeRepositoryPort = employeeRepositoryPort;
    }

    @Override
    public void createEmployee(String cpf, BigDecimal salary) {
        Employee employee = new Employee(cpf, salary);
        employeeRepositoryPort.save(employee);
    }

    @Override
    public Optional<Employee> getEmployee(String cpf) {
        // Clean/normalize CPF before looking up
        String cleanedCpf = cpf.replaceAll("\\D", "");
        return employeeRepositoryPort.findByCpf(cleanedCpf);
    }
}
