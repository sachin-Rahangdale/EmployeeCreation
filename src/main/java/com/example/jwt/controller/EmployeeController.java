package com.example.jwt.controller;

import com.example.jwt.dto.EmployeeCreateDto;
import com.example.jwt.dto.EmployeeResponseDto;
import com.example.jwt.model.Employee;
import com.example.jwt.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/emp")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/add")
    public ResponseEntity<String> createEmployee(@RequestBody EmployeeCreateDto employeeCreateDto){
        employeeService.addEmployee(employeeCreateDto);
        return ResponseEntity.status(HttpStatus.CREATED).body("employee created succesfully");
    }
    @GetMapping("/all")
    public ResponseEntity<List<EmployeeResponseDto>> getAllEmployeee(){
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }
}
