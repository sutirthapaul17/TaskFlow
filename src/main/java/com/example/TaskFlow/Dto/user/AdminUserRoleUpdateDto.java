package com.example.TaskFlow.Dto.user;

import com.example.TaskFlow.Entity.Types.Role;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AdminUserRoleUpdateDto {

    @NotNull(message = "Role is required")
    private Role role;
}

