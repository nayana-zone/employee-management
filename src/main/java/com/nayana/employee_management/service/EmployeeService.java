package com.nayana.employee_management.service;


import com.nayana.employee_management.entity.Employee;
import com.nayana.employee_management.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository){
        this.employeeRepository = employeeRepository;
    }

    //Create Employee
    public Employee saveEmployee(Employee employee){
        return employeeRepository.save(employee);
    }

    //Get All Employees
    public List<Employee> getAllEmployees(){
        return employeeRepository.findAll();
    }

    //Get Employee By Id
    public Optional<Employee> getEmployeeById(Long id){
        return employeeRepository.findById(id);
    }

    //Update Employee
    public Employee updateEmployee(Long id, Employee employee) {
        Employee existingEmployee = employeeRepository.findById(id).orElse(null);

        if (existingEmployee != null) {
            existingEmployee.setName(employee.getName());
            existingEmployee.setDepartment(employee.getDepartment());
            existingEmployee.setSalary(employee.getSalary());

            return employeeRepository.save(existingEmployee);
        }

        throw new RuntimeException("Employee not found");
    }

    // Delete Employee
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }


}
