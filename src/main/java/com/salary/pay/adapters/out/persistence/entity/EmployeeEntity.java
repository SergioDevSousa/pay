package com.salary.pay.adapters.out.persistence.entity;

import com.salary.pay.domain.model.Employee;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "employees")
public class EmployeeEntity {

    @Id
    @Column(name = "cpf", length = 11, nullable = false)
    private String cpf;

    @Column(name = "salary", precision = 15, scale = 2, nullable = false)
    private BigDecimal salary;

    public EmployeeEntity() {}

    public EmployeeEntity(String cpf, BigDecimal salary) {
        this.cpf = cpf;
        this.salary = salary;
    }

    public static EmployeeEntity fromDomain(Employee employee) {
        return new EmployeeEntity(employee.getCpf(), employee.getSalary());
    }

    public Employee toDomain() {
        return new Employee(this.cpf, this.salary);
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
