package com.example.TaskFlow.Service;

import com.example.TaskFlow.Dto.user.UserResponseDto;
import com.example.TaskFlow.Dto.user.UserSignupRequestDto;

import java.util.List;

public interface UserService {


    UserResponseDto getUserById(Long id);

    UserResponseDto getUserByEmail(String email);

    UserResponseDto updateUserProfile(Long id);

    //Admin functions
    List<UserResponseDto> getAllUsers();
    public void deleteUser(Long id);
    UserResponseDto promoteToAdmin(Long userId);


}
