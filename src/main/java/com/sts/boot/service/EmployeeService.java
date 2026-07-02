package com.sts.boot.service;

import com.sts.boot.model.Employee;
import com.sts.boot.model.EmployeeResponse;

import java.util.List;

public interface EmployeeService {
    List<EmployeeResponse> getAll();
    EmployeeResponse get(int empId);
    EmployeeResponse saveEmployee(Employee employee);
    EmployeeResponse update(Employee employee);
    EmployeeResponse delete(int empId);
}
