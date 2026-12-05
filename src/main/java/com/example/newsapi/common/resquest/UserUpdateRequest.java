package com.example.newsapi.common.resquest;

import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.Date;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserUpdateRequest {
    @Size(min = 8, max = 100, message = "PASSWORD_INVALID")
    String password;
    String firstName;
    String lastName;
    Date birthDate;
}
