package com.likelion.session.week8.controller.user;

import com.likelion.session.week8.dto.user.UserMeResponse;
import com.likelion.session.week8.dto.user.requestDto.UserLoginRequestDto;
import com.likelion.session.week8.dto.user.requestDto.UserLoginResponseDto;
import com.likelion.session.week8.dto.user.requestDto.UserSignupRequestDto;
import com.likelion.session.week8.security.JwtTokenProvider;
import com.likelion.session.week8.service.user.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.likelion.session.week8.dto.user.requestDto.UserPasswordChangeRequestDto;

@RestController
@AllArgsConstructor
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    private final JwtTokenProvider jwtTokenProvider;

    // 회원가입
    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody UserSignupRequestDto requestDto) {
        userService.signup(requestDto);
        return ResponseEntity.ok("회원가입 성공!");
    }

    // 로그인
    @PostMapping("/login")
    public ResponseEntity<UserLoginResponseDto> login(@RequestBody UserLoginRequestDto requestDto) {
        UserLoginResponseDto response = userService.login(requestDto);
        return ResponseEntity.ok(response);
    }

    // 내 정보 조회
    @GetMapping("/me")
    public ResponseEntity<UserMeResponse> getMyInfo(
            @RequestHeader("Authorization") String authorizationHeader
    ) {
        String token = authorizationHeader.replace("Bearer ", "");
        String email = jwtTokenProvider.getEmail(token);

        UserMeResponse response = userService.getMyInfo(email);

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/password")
    public ResponseEntity<String> changePassword(
            @RequestHeader("Authorization") String authorizationHeader,
            @RequestBody UserPasswordChangeRequestDto requestDto
    ) {
        String token = authorizationHeader.replace("Bearer ", "");
        String email = jwtTokenProvider.getEmail(token);

        userService.changePassword(email, requestDto);

        return ResponseEntity.ok("비밀번호 변경 성공!");
    }
}