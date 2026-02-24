package com.example.emp_mngmnt_syst.service;

import com.example.emp_mngmnt_syst.dto.EmployeeRequest;
import com.example.emp_mngmnt_syst.dto.EmployeeResponse;

import java.util.List;

public interface EmployeeService {
    EmployeeResponse createEmployee(EmployeeRequest request);

    List<EmployeeResponse> getAllEmployees();

    EmployeeResponse getEmployeeById(Long id);

    EmployeeResponse updateEmployee(Long id, EmployeeRequest request);

    void  deleteEmployee(Long id);
}
