package com.example.jwt.service;

import com.example.jwt.dto.EmployeeCreateDto;
import com.example.jwt.dto.EmployeeResponseDto;
import com.example.jwt.emun.Role;
import com.example.jwt.model.Employee;
import com.example.jwt.repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService implements UserDetailsService {
    @Autowired
    private EmployeeRepo employeeRepo;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public String addEmployee(EmployeeCreateDto employeeCreateDto){
        Employee emp = new Employee();
        emp.setUsername(employeeCreateDto.getUsername());
        emp.setRole(Role.EMPLOYEE);
        emp.setPassword(passwordEncoder.encode(employeeCreateDto.getPassword()));
        employeeRepo.save(emp);
        return " new user created succesfully";
    }

    public List<EmployeeResponseDto> getAllEmployees() {
        return employeeRepo.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private EmployeeResponseDto mapToResponse(Employee employee) {
        EmployeeResponseDto dto = new EmployeeResponseDto();
        dto.setUsername(employee.getUsername());
        dto.setRole(employee.getRole());
        return dto;
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return employeeRepo.findByUsername(username)
                .orElseThrow(()->new RuntimeException("user not found with that name"));
    }
}
