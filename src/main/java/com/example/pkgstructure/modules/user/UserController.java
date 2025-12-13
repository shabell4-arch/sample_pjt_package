package com.example.pkgstructure.modules.user;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<UserDto.Response> signUp(@RequestBody UserDto.SignUpRequest request) {
        return ResponseEntity.ok(userService.register(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto.Response> getUser(@PathVariable Long id) {
        return ResponseEntity.ok(userService.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<UserDto.Response>> getUsers(
            @RequestParam(required = false) String name,
            @RequestParam(required = false, defaultValue = "false") boolean activeOnly) {
        
        if (activeOnly) {
            return ResponseEntity.ok(userService.findActiveUsers());
        } else if (name != null && !name.isBlank()) {
            return ResponseEntity.ok(userService.findByName(name));
        } else {
            return ResponseEntity.ok(userService.findAll());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDto.Response> updateUser(
            @PathVariable Long id,
            @RequestBody UserDto.UpdateRequest request) {
        return ResponseEntity.ok(userService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.delete(id);
        return ResponseEntity.ok().build();
    }
}
