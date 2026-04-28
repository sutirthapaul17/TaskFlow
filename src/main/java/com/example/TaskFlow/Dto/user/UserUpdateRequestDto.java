package com.example.TaskFlow.Dto.user;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserUpdateRequestDto {

    @Size(min=2,max=50)
    private String name;

    @Email(message = "Invalid email format")
    private String email;
}
