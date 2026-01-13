package com.example.spring_standard_01.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class SignUpRequest {

    @NotBlank
    @Size(min = 2, message = "이름은 2글자 이상이어야 합니다!")
    private String name;

    @Min(value = 18, message = "18세 미만은 회원가입이 불가능!")
    private int age;
}
