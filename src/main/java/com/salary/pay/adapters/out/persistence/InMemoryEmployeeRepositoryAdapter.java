package com.salary.pay.adapters.out.persistence;

import com.salary.pay.domain.model.Employee;
import com.salary.pay.ports.out.EmployeeRepositoryPort;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryEmployeeRepositoryAdapter implements EmployeeRepositoryPort {

    private final Map<String, Employee> store = new ConcurrentHashMap<>();

    @Override
    public void save(Employee employee) {
        store.put(employee.getCpf(), employee);
    }

    @Override
    public Optional<Employee> findByCpf(String cpf) {
        return Optional.ofNullable(store.get(cpf));
    }
}
