package com.example.project.modules.user;

import com.example.project.modules.user.domain.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

public class UserDto {

    // 회원가입 요청 DTO
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SignUpRequest {
        private String email;
        private String name;
    }

    // 회원 정보 응답 DTO
    @Getter
    @AllArgsConstructor
    public static class Response {
        private Long id;
        private String email;
        private String name;

        // Entity -> DTO 변환 메서드
        public static Response from(User user) {
            return new Response(user.getId(), user.getEmail(), user.getName());
        }
    }
}