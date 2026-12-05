package com.example.newsapi.common.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ErrorCode {
    UNCATEGORIZED_EXCEPTION(9999, "Uncategorized Error"),
    INVALID_KEY(1001, "Invalid message key"),
    USER_NOT_EXISTED(1002, "User not found"),
    USER_EXISTED(1003, "User already exists"),
    USERNAME_INVALID(1004, "Username must be at least 3 characters"),
    PASSWORD_INVALID(1005, "Password must be at least 8 characters"),
    UNAUTHENTICATED(1006, "Unauthenticated"),
    NEWS_NOT_FOUND(1007, "News not found"),
    INVALID_FILE_PATH(1008, "Invalid file path"),
    ;
    private int code;
    private String message;
}
