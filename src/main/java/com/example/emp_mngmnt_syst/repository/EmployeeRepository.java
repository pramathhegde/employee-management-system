package com.example.emp_mngmnt_syst.repository;

import com.example.emp_mngmnt_syst.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}