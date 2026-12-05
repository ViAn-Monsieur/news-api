package com.example.newsapi.common.resquest;


import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AuthenticationRequest {
    @Size(min = 3, max = 100, message = "USERNAME_INVALID")
    String username;
    @Size(min = 8, max = 100, message = "PASSWORD_INVALID")
    String password;
}
