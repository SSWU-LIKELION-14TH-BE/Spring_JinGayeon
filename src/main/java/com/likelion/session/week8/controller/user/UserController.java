package com.likelion.session.week8.controller.user;

import com.likelion.session.week8.dto.user.UserMeResponse;
import com.likelion.session.week8.dto.user.requestDto.UserLoginRequestDto;
import com.likelion.session.week8.dto.user.requestDto.UserLoginResponseDto;
import com.likelion.session.week8.dto.user.requestDto.UserPasswordChangeRequestDto;
import com.likelion.session.week8.dto.user.requestDto.UserSignupRequestDto;
import com.likelion.session.week8.security.JwtTokenProvider;
import com.likelion.session.week8.service.user.UserService;
import com.likelion.session.week9.apiPayload.code.SuccessStatus;
import com.likelion.session.week9.apiPayload.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    private final JwtTokenProvider jwtTokenProvider;

    // 회원가입
    @PostMapping("/signup")
    public ApiResponse<String> signup(@RequestBody @Valid UserSignupRequestDto requestDto) {
        userService.signup(requestDto);
        return ApiResponse.of(SuccessStatus._OK, "회원가입 성공!");
    }

    // 로그인
    @PostMapping("/login")
    public ApiResponse<UserLoginResponseDto> login(@RequestBody UserLoginRequestDto requestDto) {
        UserLoginResponseDto response = userService.login(requestDto);
        return ApiResponse.of(SuccessStatus._OK, response);
    }

    // 내 정보 조회
    @GetMapping("/me")
    public ApiResponse<UserMeResponse> getMyInfo(
            @RequestHeader("Authorization") String authorizationHeader
    ) {
        String token = authorizationHeader.replace("Bearer ", "");
        String email = jwtTokenProvider.getEmail(token);

        UserMeResponse response = userService.getMyInfo(email);

        return ApiResponse.of(SuccessStatus._OK, response);
    }

    // 비밀번호 변경
    @PatchMapping("/password")
    public ApiResponse<String> changePassword(
            @RequestHeader("Authorization") String authorizationHeader,
            @RequestBody @Valid UserPasswordChangeRequestDto requestDto
    ) {
        String token = authorizationHeader.replace("Bearer ", "");
        String username = jwtTokenProvider.getEmail(token);

        userService.changePassword(username, requestDto);

        return ApiResponse.of(SuccessStatus._OK, "비밀번호가 변경되었습니다.");
    }
}
