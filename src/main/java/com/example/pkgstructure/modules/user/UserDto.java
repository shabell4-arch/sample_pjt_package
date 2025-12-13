package com.example.pkgstructure.modules.user;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

public class UserDto {

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SignUpRequest {
        private String email;
        private String name;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UpdateRequest {
        private String name;
        private String useYn;
        private String modifier; // 누가 수정했는지
    }

    @Getter
    @AllArgsConstructor
    @Builder
    public static class Response {
        private Long id;
        private String email;
        private String name;
        private String useYn;
        private String regDate;
        private String modDate;
        private String modifier;

        public static Response from(User user) {
            return Response.builder()
                    .id(user.getId())
                    .email(user.getEmail())
                    .name(user.getName())
                    .useYn(user.getUseYn())
                    .regDate(user.getRegDate() != null ? user.getRegDate().toString() : null)
                    .modDate(user.getModDate() != null ? user.getModDate().toString() : null)
                    .modifier(user.getModifier())
                    .build();
        }
    }
}
