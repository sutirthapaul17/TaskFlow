package com.example.TaskFlow.Controller;


import com.example.TaskFlow.Advices.ApiResponse;
import com.example.TaskFlow.Dto.user.LoginResponseDto;
import com.example.TaskFlow.Dto.user.UserLoginRequestDto;
import com.example.TaskFlow.Dto.user.UserResponseDto;
import com.example.TaskFlow.Dto.user.UserSignupRequestDto;
import com.example.TaskFlow.Service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;


    @PostMapping("/signUp")
    public ResponseEntity<ApiResponse<UserResponseDto>> signUp(@RequestBody @Valid UserSignupRequestDto dto) {
        System.out.println("AuthController signUp HIT");

        UserResponseDto user = authService.signUp(dto);

        ApiResponse<UserResponseDto> response =
                new ApiResponse<>(user);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponseDto>> login(@RequestBody @Valid UserLoginRequestDto dto){

        LoginResponseDto res = authService.login(dto);
        ApiResponse<LoginResponseDto> response =
                new ApiResponse<>(res);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }
}
