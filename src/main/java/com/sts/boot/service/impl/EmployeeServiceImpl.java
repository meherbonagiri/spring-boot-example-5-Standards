package com.sts.boot.service.impl;


import com.sts.boot.exception.EmployeeNotFoundException;
import com.sts.boot.model.Employee;
import com.sts.boot.model.EmployeeResponse;
import com.sts.boot.service.EmployeeService;
import com.sts.boot.util.EmployeeStatusCodes;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private Map<Integer, Employee> employeeMap = new HashMap<>();

    public EmployeeServiceImpl() {
        employeeMap.put(123, new Employee(123, "John", "Developer", 5.0f, "Java, Spring Boot"));
        employeeMap.put(234, new Employee(234, "Jane", "Tester", 3.0f, "Selenium, JUnit"));
        employeeMap.put(345, new Employee(345, "Mike", "Manager", 10.0f, "Project Management"));
    }

    @Override
    public List<EmployeeResponse> getAll() {
        List<EmployeeResponse> response = new ArrayList<>();
        try {
            List<Employee> values = new ArrayList<>(employeeMap.values());
            for (Employee emp : values) {
                response.add(new EmployeeResponse(emp, null, null));
            }
        } catch (Exception e) {
            response.add(new EmployeeResponse(null, EmployeeStatusCodes.FETCH_ERROR.getCode(), EmployeeStatusCodes.FETCH_ERROR.getDescription()));
        }
        return response;
    }

    @Override
    public EmployeeResponse get(int empId) {
        EmployeeResponse employeeResponse;
        try {
            Employee employee = employeeMap.get(empId);
            if (employee == null) {
                throw new EmployeeNotFoundException();
            } else {
                employeeResponse = new EmployeeResponse(employee, null, null);
            }
        } catch (EmployeeNotFoundException e) {
            employeeResponse = new EmployeeResponse(null, EmployeeStatusCodes.EMPLOYEE_NOT_FOUND.getCode(), EmployeeStatusCodes.EMPLOYEE_NOT_FOUND.getDescription() + " empId=" + empId);
        } catch (Exception e) {
            employeeResponse = new EmployeeResponse(null, EmployeeStatusCodes.SERVER_ERROR.getCode(), EmployeeStatusCodes.SERVER_ERROR.getDescription());
        }

        return employeeResponse;
    }

    @Override
    public EmployeeResponse saveEmployee(Employee employee) {
        try {
            employeeMap.put(employee.getEmpId(), employee);
        } catch (Exception exception) {
            return new EmployeeResponse(null, EmployeeStatusCodes.SERVER_ERROR.getCode(), EmployeeStatusCodes.SERVER_ERROR.getDescription());
        }
        return new EmployeeResponse(null, EmployeeStatusCodes.SUCCESSFULLY_CREATED.getCode(), EmployeeStatusCodes.SUCCESSFULLY_CREATED.getDescription());
    }

    @Override
    public EmployeeResponse delete(int empId) {
        try {
            employeeMap.remove(empId);
        } catch (Exception exception) {
            return new EmployeeResponse(null, EmployeeStatusCodes.SERVER_ERROR.getCode(), EmployeeStatusCodes.SERVER_ERROR.getDescription());
        }
        return new EmployeeResponse(null, EmployeeStatusCodes.SUCCESSFULLY_DELETED.getCode(), EmployeeStatusCodes.SUCCESSFULLY_DELETED.getDescription() + " with empId=" + empId);
    }

    @Override
    public EmployeeResponse update(Employee employee) {

        EmployeeResponse employeeResponse;
        try {
            Employee employee1 = employeeMap.get(employee.getEmpId());

            if (employee1 == null) {
                throw new EmployeeNotFoundException();
            } else {
                // employee1= new Employee(123, "John", "Developer", 5.0f, "Java, Spring Boot")
                String existingSkills = employee1.getSkills(); // Java, Spring Boot
                String updatedSkills = existingSkills.concat(", ").concat(employee.getSkills()); // Java, Spring Boot Kafka,
                employee1.setSkills(updatedSkills);  // employee1= new Employee(123, "John", "Developer", 5.0f, " Java, Spring Boot Kafka")
                Employee updatedEmployee = employeeMap.put(employee.getEmpId(), employee1);
                if (updatedEmployee != null) {
                    employeeResponse = new EmployeeResponse(null, EmployeeStatusCodes.SUCCESSFULLY_UPDATED.getCode(), EmployeeStatusCodes.SUCCESSFULLY_UPDATED.getDescription() + " with skill=" + updatedSkills);
                } else {
                    employeeResponse = new EmployeeResponse(null, EmployeeStatusCodes.SERVER_ERROR.getCode(), EmployeeStatusCodes.SERVER_ERROR.getDescription());
                }
            }
        } catch (EmployeeNotFoundException e) {
            employeeResponse = new EmployeeResponse(null, EmployeeStatusCodes.EMPLOYEE_NOT_FOUND.getCode(), EmployeeStatusCodes.EMPLOYEE_NOT_FOUND.getDescription() + " with empId=" + employee.getEmpId());
        }

        return employeeResponse;
    }

}
