package com.likelion.session.week8.dto.user.requestDto;

import lombok.Getter;

@Getter
public class UserPasswordChangeRequestDto {
    private String currentPassword;
    private String newPassword;
    private String confirmPassword;
}