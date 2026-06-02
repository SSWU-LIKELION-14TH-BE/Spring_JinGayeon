package com.likelion.session.week8.dto.user.requestDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class UserLoginResponseDto {
    private String username;
    private String token;
}