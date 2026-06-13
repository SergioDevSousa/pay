package com.salary.pay.adapters.out.persistence;

import com.salary.pay.adapters.out.persistence.entity.EmployeeEntity;
import com.salary.pay.adapters.out.persistence.repository.SpringDataEmployeeRepository;
import com.salary.pay.domain.model.Employee;
import com.salary.pay.ports.out.EmployeeRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class JpaEmployeeRepositoryAdapter implements EmployeeRepositoryPort {

    private final SpringDataEmployeeRepository repository;

    public JpaEmployeeRepositoryAdapter(SpringDataEmployeeRepository repository) {
        this.repository = repository;
    }

    @Override
    public void save(Employee employee) {
        EmployeeEntity entity = EmployeeEntity.fromDomain(employee);
        repository.save(entity);
    }

    @Override
    public Optional<Employee> findByCpf(String cpf) {
        return repository.findById(cpf)
                .map(EmployeeEntity::toDomain);
    }
}
