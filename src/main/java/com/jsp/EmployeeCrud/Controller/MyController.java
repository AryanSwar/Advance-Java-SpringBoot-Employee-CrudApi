package com.jsp.EmployeeCrud.Controller;

import com.jsp.EmployeeCrud.model.Employee;
import com.jsp.EmployeeCrud.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MyController {

    @Autowired
    EmployeeService service;

    @PostMapping("/save")
    public Employee save(@RequestBody Employee employee)
    {
        return service.saveEmployee(employee);
    }

    @GetMapping("/findEmployee")
    public Employee findById(@RequestParam int id)
    {
        return service.findEmployee(id);
    }

    @GetMapping("/employee")
    public List<Employee> findAllEmployee()
    {
        return service.findAllEmployee();
    }

    @PutMapping("/employee/update")
    public Employee updateEmployee(@RequestBody Employee employee)
    {
        return service.updateEmployee(employee);
    }

    @DeleteMapping("/employee/delete")
    public String deleteEmployee(@RequestParam int id)
    {
        service.deleteEmployee(id);
        return "Employee deleted successfully";
    }
}
