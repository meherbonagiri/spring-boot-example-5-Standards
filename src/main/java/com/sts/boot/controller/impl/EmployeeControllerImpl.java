package com.sts.boot.controller.impl;

import com.sts.boot.controller.EmployeeController;
import com.sts.boot.model.Employee;
import com.sts.boot.model.EmployeeResponse;
import com.sts.boot.service.impl.EmployeeServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeControllerImpl implements EmployeeController {

    @Autowired
    private EmployeeServiceImpl employeeServiceImpl;

    @Override
    @GetMapping("/health")
    public String healthCheck() {
        return "Application is running fine";
    }

    @Override
    @GetMapping
    public List<EmployeeResponse> getAll() {
        return employeeServiceImpl.getAll();
    }

    @Override
    @GetMapping("/{empId}")
    public EmployeeResponse get(@PathVariable int empId) {
        return employeeServiceImpl.get(empId);
    }

    @Override
    @PostMapping
    public EmployeeResponse save(@RequestBody Employee employee) {
        return employeeServiceImpl.saveEmployee(employee);
    }

    @Override
    @DeleteMapping("/{empId}")
    public EmployeeResponse delete(@PathVariable int empId) {
        return employeeServiceImpl.delete(empId);
    }

    @Override
    @PutMapping
    public EmployeeResponse update(@RequestBody Employee employee) {
        return employeeServiceImpl.update(employee);
    }
}