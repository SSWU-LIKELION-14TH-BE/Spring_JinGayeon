package com.likelion.session.week8.dto.user.requestDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

//로그인 응답 DTO
@Data
@AllArgsConstructor
@Builder
public class UserLoginResponseDto {
    private String email;
    private String token;
}