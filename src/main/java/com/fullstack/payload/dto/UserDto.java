package com.fullstack.payload.dto;

import com.fullstack.domain.UserRole;
import lombok.Data;

import java.time.LocalDateTime;


@Data
public class UserDto {

    private Long id;

    private String fullName;

    private String email;

    private String phone;

    private UserRole role;

    private String password;

    private String branch;

    private Long branchId;

    private Long storeId;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime lastLogin;
}
