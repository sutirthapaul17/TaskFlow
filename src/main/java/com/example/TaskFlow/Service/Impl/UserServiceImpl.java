package com.example.TaskFlow.Service.Impl;

import com.example.TaskFlow.Dto.user.UserResponseDto;
import com.example.TaskFlow.Entity.User;
import com.example.TaskFlow.Repository.UserRepo;
import com.example.TaskFlow.Service.UserService;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;

import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import java.util.List;
import java.util.MissingResourceException;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService, UserDetailsService {


    private final UserRepo userRepo;
    private final ModelMapper modelMapper;



    @Override
    public UserResponseDto getUserById(Long id) {
        User user = userRepo.findById(id).orElseThrow(()-> new BadCredentialsException("User not found with id :"+id));

        return modelMapper.map(user,UserResponseDto.class);
    }

    @Override
    public UserResponseDto getUserByEmail(String email) {
        return null;
    }

    @Override
    public UserResponseDto updateUserProfile(Long id) {
        return null;
    }

    @Override
    public List<UserResponseDto> getAllUsers() {
        return List.of();
    }

    @Override
    public void deleteUser(Long id) {

    }

    @Override
    public UserResponseDto promoteToAdmin(Long userId) {
        return null;
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepo.findByUserNameOrEmail(username,username).orElseThrow(
                () -> new BadCredentialsException("User not found with userName"+username)
        );
    }
}
