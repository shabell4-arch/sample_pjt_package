package com.example.pkgstructure.modules.user;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    private Long id;
    private String email;
    private String name;
    private String useYn;
    private LocalDateTime regDate;
    private LocalDateTime modDate;
    private String modifier;
}
