package com.example.TaskFlow.Service;

import com.example.TaskFlow.Dto.user.LoginResponseDto;
import com.example.TaskFlow.Dto.user.UserLoginRequestDto;
import com.example.TaskFlow.Dto.user.UserResponseDto;
import com.example.TaskFlow.Dto.user.UserSignupRequestDto;

public interface AuthService {

    public LoginResponseDto login(UserLoginRequestDto dto);

    public UserResponseDto signUp(UserSignupRequestDto dto);

    public LoginResponseDto refreshToken(String refreshToken);


}
