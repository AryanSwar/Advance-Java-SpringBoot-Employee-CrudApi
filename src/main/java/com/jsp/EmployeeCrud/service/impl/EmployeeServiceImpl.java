package com.jsp.EmployeeCrud.service.impl;

import com.jsp.EmployeeCrud.model.Employee;
import com.jsp.EmployeeCrud.repository.EmployeeRepository;
import com.jsp.EmployeeCrud.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService
{
    @Autowired
    EmployeeRepository employeeRepository;
    @Override
    public Employee saveEmployee(Employee employee)
    {

        return employeeRepository.save(employee);
    }

    @Override
    public Employee findEmployee(int id)
    {
        return employeeRepository.findById(id).orElseThrow(()->new RuntimeException("Employee not found"));

    }

    @Override
    public List<Employee> findAllEmployee()
    {

        return employeeRepository.findAll();
    }

    @Override
    public Employee updateEmployee(Employee employee)
    {
        Employee employee1 = employeeRepository.findById(employee.getId()).orElseThrow(()->new RuntimeException("Employee not found"));
        return employeeRepository.save(employee);
    }

    @Override
    public void deleteEmployee(int id)
    {
        Employee employee = employeeRepository.findById(id).orElseThrow(()-> new RuntimeException("Employee not found"));
        employeeRepository.delete(employee);
    }
}
