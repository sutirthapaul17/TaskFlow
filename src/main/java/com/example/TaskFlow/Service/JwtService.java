package com.example.TaskFlow.Service;

import com.example.TaskFlow.Dto.user.UserResponseDto;
import com.example.TaskFlow.Entity.User;

public interface JwtService {

    public String generateAccessToken(User user);

    public String generateRefreshToken(User user);

    public boolean validateToken(String token);

    public Long extractUserIdFromToken(String token);
}
