package com.example.TaskFlow.Service.Impl;

import com.example.TaskFlow.Dto.user.LoginResponseDto;
import com.example.TaskFlow.Dto.user.UserLoginRequestDto;
import com.example.TaskFlow.Dto.user.UserResponseDto;
import com.example.TaskFlow.Dto.user.UserSignupRequestDto;
import com.example.TaskFlow.Entity.User;
import com.example.TaskFlow.Repository.UserRepo;
import com.example.TaskFlow.Service.AuthService;
import com.example.TaskFlow.Service.JwtService;
import com.example.TaskFlow.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepo userRepo;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final UserService userService;

    @Override
    public LoginResponseDto login(UserLoginRequestDto dto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        dto.getUserNameOrEmail(),dto.getHashedPassword()
                )
        );

        User user = (User) authentication.getPrincipal();
        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);
        assert user != null;
        return  new LoginResponseDto(user.getId(),refreshToken,accessToken);

    }

    @Override
    public UserResponseDto signUp(UserSignupRequestDto dto) {
        User user = modelMapper.map(dto, User.class);
        if (checkIfUserExist(user)){
            throw  new BadCredentialsException("User already exists");
        }

        user.setHashedPassword(passwordEncoder.encode(user.getHashedPassword()));
        User saveduser = userRepo.save(user);
        return modelMapper.map(saveduser,UserResponseDto.class);
    }

    @Override
    public LoginResponseDto refreshToken(String refreshToken) {
        Long userId = jwtService.extractUserIdFromToken(refreshToken);
        UserResponseDto dto = userService.getUserById(userId);

        String accessToken = jwtService.generateAccessToken(modelMapper.map(dto,User.class));
        return new LoginResponseDto(userId,refreshToken,accessToken);
    }

    //==============Helper function=======
    private boolean checkIfUserExist(User user){
        if(userRepo.existsByUserName(user.getUsername())){
            return true;
        } else return userRepo.existsByEmail(user.getEmail());
    }
}
