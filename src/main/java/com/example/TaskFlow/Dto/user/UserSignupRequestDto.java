package com.example.TaskFlow.Dto.user;

import com.example.TaskFlow.Entity.Types.Role;
import jakarta.persistence.Column;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;


@Data
public class UserSignupRequestDto {
    @NotBlank(message = "Name is required")
    @Size(min = 2,max = 50)
    private String name;

    @NotBlank(message = "Username is must")
    @Column(unique = true)
    @Size(min = 3,max = 50)
    private String userName;

    @NotBlank(message = "Email is mandatory")
    @Email(message = "Invalid email format")
    @Column(unique = true)
    private String email;

    @NotBlank(message = "Please enter your password")
    @Size(min = 6,message = "Password must be at least 6 characters long")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{6,}$",
            message = "Password must be at least 6 characters long and include uppercase, lowercase, number, and special character"
    )
    private String hashedPassword;

    @NotNull(message = "Set your role")
    private Role role;

}
