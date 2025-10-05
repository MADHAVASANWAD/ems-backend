package com.emp.ems_backend.controller;

import com.emp.ems_backend.entity.Employee;
import com.emp.ems_backend.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin("*")
@RestController
@RequestMapping("/emp")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/insert")
    public ResponseEntity insertEmployee(@RequestBody Employee employee){
        return new ResponseEntity<Employee>(employeeService.insertEmp(employee), HttpStatus.CREATED);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity getEmployeeById(@PathVariable long id){
        return new ResponseEntity<Employee>(employeeService.getEmployeeById(id), HttpStatus.FOUND);
    }

    @GetMapping
    public ResponseEntity getAllEmployee(){
        return new ResponseEntity<List<Employee>>(employeeService.getAllEmployees(), HttpStatus.OK);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity updateEmployeeById(@PathVariable long id,@RequestBody Employee employee){
        return new ResponseEntity<Employee>(employeeService.updateEmployeeById(id,employee), HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity deleteEmployeeById(@PathVariable long id){
        return new ResponseEntity<String>(employeeService.deleteEmployeeById(id), HttpStatus.OK);
    }
}
