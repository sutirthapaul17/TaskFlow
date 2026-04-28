package com.example.TaskFlow.Dto.user;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class UserLoginRequestDto {
    @NotBlank(message = "Username or Email is required")
    private String userNameOrEmail;

    @NotBlank(message = "Password is required")
    private String hashedPassword;
}
