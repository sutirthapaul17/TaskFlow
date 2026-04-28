package com.example.TaskFlow.Dto.user;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;


public record LoginResponseDto(
        Long id,
        String refreshToken,
        String accessToken

) {
}
