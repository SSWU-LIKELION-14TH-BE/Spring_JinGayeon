package com.likelion.session.week8.dto.user.requestDto;

import lombok.Data;

//로그인 요청 DTO
@Data
public class UserLoginRequestDto {
    private String username;
    private String password;
}