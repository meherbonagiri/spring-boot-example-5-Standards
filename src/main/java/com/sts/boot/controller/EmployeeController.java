package com.sts.boot.controller;

import com.sts.boot.model.Employee;
import com.sts.boot.model.EmployeeResponse;

import java.util.List;

public interface EmployeeController {

    public String healthCheck();

    public List<EmployeeResponse> getAll();

    public EmployeeResponse get(int empId);

    public EmployeeResponse save(Employee employee);

    public EmployeeResponse delete(int empId);

    public EmployeeResponse update(Employee employee);
}
