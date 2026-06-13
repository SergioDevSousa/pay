package com.salary.pay.adapters.out.persistence.repository;

import com.salary.pay.adapters.out.persistence.entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataEmployeeRepository extends JpaRepository<EmployeeEntity, String> {
}
