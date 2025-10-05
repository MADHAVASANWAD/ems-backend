package com.emp.ems_backend.service;

import com.emp.ems_backend.entity.Employee;
import com.emp.ems_backend.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;
    private Employee emp;

    public Employee insertEmp(Employee employee){
        return employeeRepository.save(employee);
    }

    public Employee getEmployeeById(long id){
        return employeeRepository.findById(id).orElseThrow(()->new IllegalArgumentException("employee not found with this id"));
    }

    public List<Employee> getAllEmployees(){
        return employeeRepository.findAll();
    }

    public Employee updateEmployeeById(long id, Employee employee){
            Employee emp = getEmployeeById(id);
            emp.setFirstName(employee.getFirstName());
            emp.setLastName(employee.getLastName());
            emp.setEmail(employee.getEmail());

            return employeeRepository.save(emp);
    }


    public String deleteEmployeeById(long id){
       Employee emp = getEmployeeById(id);
        employeeRepository.delete(emp);
        return "employee deleted ...";
    }
}
