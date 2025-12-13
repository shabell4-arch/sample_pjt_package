package com.example.pkgstructure.modules.user;

import com.example.pkgstructure.modules.user.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    private final UserMapper userMapper;

    // 회원가입
    @Transactional
    public UserDto.Response register(UserDto.SignUpRequest request) {
        if (userMapper.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("이미 존재하는 이메일입니다.");
        }

        User user = User.builder()
                .email(request.getEmail())
                .name(request.getName())
                .useYn("Y")
                .regDate(LocalDateTime.now())
                .build();
        
        userMapper.insert(user);

        return UserDto.Response.from(user);
    }

    // ID로 조회
    public UserDto.Response findById(Long id) {
        User user = userMapper.selectById(id)
                .orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다."));
        return UserDto.Response.from(user);
    }

    // 이름 포함 조회
    public List<UserDto.Response> findByName(String name) {
        return userMapper.selectByNameContaining(name).stream()
                .map(UserDto.Response::from)
                .collect(Collectors.toList());
    }

    // 사용중인 사용자 조회
    public List<UserDto.Response> findActiveUsers() {
        return userMapper.selectByUseYn("Y").stream()
                .map(UserDto.Response::from)
                .collect(Collectors.toList());
    }

    // 전체 조회
    public List<UserDto.Response> findAll() {
        return userMapper.selectAll().stream()
                .map(UserDto.Response::from)
                .collect(Collectors.toList());
    }

    // 사용자 수정
    @Transactional
    public UserDto.Response update(Long id, UserDto.UpdateRequest request) {
        User user = userMapper.selectById(id)
                .orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다."));
        
        user.setName(request.getName());
        if (request.getUseYn() != null) {
            user.setUseYn(request.getUseYn());
        }
        
        user.setModDate(LocalDateTime.now());
        user.setModifier(request.getModifier() != null ? request.getModifier() : "SYSTEM"); // 기본값/요청값
        
        userMapper.update(user);
        
        return UserDto.Response.from(user);
    }

    // 사용자 삭제 (Soft Delete)
    @Transactional
    public void delete(Long id) {
        User user = userMapper.selectById(id)
                .orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다."));
        
        user.setUseYn("N");
        user.setModDate(LocalDateTime.now());
        user.setModifier("SYSTEM"); 
        
        userMapper.update(user);
    }
}
