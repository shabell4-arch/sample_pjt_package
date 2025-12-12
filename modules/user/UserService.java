package com.example.project.modules.user;

import com.example.project.modules.user.domain.User;
import com.example.project.modules.user.dto.UserDto;
import com.example.project.modules.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository userRepository;

    // 회원가입
    @Transactional
    public UserDto.Response register(UserDto.SignUpRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("이미 존재하는 이메일입니다.");
        }

        User user = new User(request.getEmail(), request.getName());
        userRepository.save(user);

        return UserDto.Response.from(user);
    }

    // 전체 조회
    public List<UserDto.Response> findAll() {
        return userRepository.findAll().stream()
                .map(UserDto.Response::from)
                .collect(Collectors.toList());
    }
}