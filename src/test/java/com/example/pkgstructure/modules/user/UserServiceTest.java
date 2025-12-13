package com.example.pkgstructure.modules.user;

import com.example.pkgstructure.modules.user.mapper.UserMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @InjectMocks
    private UserService userService;

    @Mock
    private UserMapper userMapper;

    @Test
    @DisplayName("회원가입 성공")
    void register() {
        // given
        UserDto.SignUpRequest request = new UserDto.SignUpRequest("test@test.com", "Tester");
        given(userMapper.existsByEmail(request.getEmail())).willReturn(false);

        // mybatis insert returns void, so we just verify it's called
        // We can't easily mock the modification of the user object passed to insert
        // unless we use doAnswer
        // For this unit test, verifying the call might be enough, or we can assume the
        // service constructs it correctly.

        // when
        UserDto.Response response = userService.register(request);

        // then
        assertThat(response.getEmail()).isEqualTo(request.getEmail());
        assertThat(response.getName()).isEqualTo(request.getName());
        verify(userMapper).insert(any(User.class));
    }

    @Test
    @DisplayName("회원 수정 - 이름, 사용여부 변경")
    void update() {
        // given
        Long id = 1L;
        User user = User.builder()
                .email("test@test.com")
                .name("OldName")
                .useYn("Y")
                .regDate(LocalDateTime.now())
                .build();

        // Simulating the user retrieved from DB has an ID (though usually set by DB)
        // Since User class might not have setters for ID if it's strictly immutable or
        // builder used,
        // we might assume MyBatis maps it. Here we just return the object.

        given(userMapper.selectById(id)).willReturn(Optional.of(user));

        UserDto.UpdateRequest request = new UserDto.UpdateRequest("NewName", "N", "Tester");

        // when
        UserDto.Response response = userService.update(id, request);

        // then
        assertThat(response.getName()).isEqualTo("NewName");

        // UseYn is updated in the user object
        // NOTE: In the service code:
        // user.setUseYn(request.getUseYn());
        // verify(userMapper).update(user);

        // Since 'user' is a reference, it should be updated.
        assertThat(user.getUseYn()).isEqualTo("N");
        verify(userMapper).update(user);
    }

    @Test
    @DisplayName("회원 삭제 - Soft Delete")
    void delete() {
        // given
        Long id = 1L;
        User user = User.builder()
                .email("test@test.com")
                .name("Tester")
                .useYn("Y")
                .build();

        given(userMapper.selectById(id)).willReturn(Optional.of(user));

        // when
        userService.delete(id);

        // then
        assertThat(user.getUseYn()).isEqualTo("N");
        verify(userMapper).update(user);
    }
}
