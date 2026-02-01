package com.example.jwt.dto;

import com.example.jwt.emun.Role;
import lombok.Data;

@Data
public class EmployeeResponseDto {
    private String username;
    private Role role;
}
