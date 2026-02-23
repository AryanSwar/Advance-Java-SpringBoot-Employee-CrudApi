package com.jsp.EmployeeCrud.service;

import com.jsp.EmployeeCrud.model.Employee;

import java.util.List;

public interface EmployeeService {
    Employee saveEmployee(Employee employee);

    Employee findEmployee(int id);

    List<Employee> findAllEmployee();

    Employee updateEmployee(Employee employee);

    void deleteEmployee(int id);
}
