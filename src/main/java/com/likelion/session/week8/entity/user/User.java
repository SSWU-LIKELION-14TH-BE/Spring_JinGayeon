package com.likelion.session.week8.entity.user;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter // 값 읽기
@AllArgsConstructor // 빌더 사용을 위함
@Builder // 생성자 대신 가독성 향상
@NoArgsConstructor(access = AccessLevel.PROTECTED) // JPA
@Table(name="users") // user는 예약어라 보통 users 또는 members를 씀
public class User {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        //아이디
        @Column(nullable = false, unique = true)
        private String username;

        // 로그인 시 아이디로 사용되는 이메일
        @Column(name = "email", length = 50, unique = true)
        private String email;

        @Column(name = "password", length = 255, nullable = false)
        private String password; // 비밀번호

        @Column(name = "name", length = 20, nullable = false)
        private String name; // 이름

        @Column(name = "profile_image", length = 1000)
        private String profileImage; // 프로필 사진

        public void changePassword(String encodedPassword) {
                this.password = encodedPassword;
        }

    }

