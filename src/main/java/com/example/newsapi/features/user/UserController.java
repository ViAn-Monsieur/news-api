package com.example.newsapi.features.user;

import com.example.newsapi.common.response.ApiResponse;
import com.example.newsapi.common.response.UserRespone;
import com.example.newsapi.common.resquest.UserCreationRequest;
import com.example.newsapi.common.resquest.UserUpdateRequest;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,  makeFinal = true)
public class UserController {
    UserService userService;

    @PostMapping
    public ApiResponse<UserRespone> createUser(@RequestBody @Valid UserCreationRequest userCreationRequest) {
        return ApiResponse.<UserRespone>builder()
                .message("User created successfully")
                .result(userService.createUser(userCreationRequest))
                .build();
    }
    @GetMapping
    public  ApiResponse<List<UserRespone>> getAllUsers() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        log.info("Authentication: {}", authentication.getName());
        log.info("Role: {}", authentication.getAuthorities());

        return ApiResponse.<List<UserRespone>>builder()
                .message("Get all users successfully")
                .result(userService.getAllUsers())
                .build();
    }
    @GetMapping({"/{userId}"})
    public ApiResponse<UserRespone> getUser(@PathVariable("userId") String userId) {
        return ApiResponse.<UserRespone>builder()
                .message("Get user successfully")
                .result(userService.getUser(userId))
                .build();
    }

    @PutMapping({"/{userId}"})
    public ApiResponse<UserRespone> updateUser(@PathVariable String userId, @RequestBody @Valid UserUpdateRequest userUpdateRequest) {
        return ApiResponse.<UserRespone>builder()
                .message("Update user successfully")
                .result(userService.updateUser(userId, userUpdateRequest))
                .build();
    }

    @DeleteMapping("/{userId}")
    public ApiResponse<Void> deleteUser(@PathVariable String userId) {
        userService.deleteUser(userId);

        return ApiResponse.<Void>builder()
                .message("Delete user successfully")
                .build();
    }
}
