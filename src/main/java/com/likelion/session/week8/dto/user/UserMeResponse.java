package com.likelion.session.week8.dto.user;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class UserMeResponse {
    private String email;
    private String name;
    private String profileImage;
}