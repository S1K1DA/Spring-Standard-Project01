package com.example.spring_standard_01.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {

    USER_LIMIT_EXCEEDED(HttpStatus.BAD_REQUEST, "가입 가능한 사용자 수를 초과했습니다."),
    DUPLICATE_NAME(HttpStatus.BAD_REQUEST, "이미 회원가입된 이름입니다."),
    INVALID_NAME(HttpStatus.BAD_REQUEST, "이름은 2글자 이상이어야 합니다.");

    private final HttpStatus status;
    private final String message;
}
