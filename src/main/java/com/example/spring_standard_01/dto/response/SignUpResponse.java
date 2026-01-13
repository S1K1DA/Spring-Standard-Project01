package com.example.spring_standard_01.dto.response;

import com.example.spring_standard_01.entity.Member;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class SignUpResponse {

    private Long id;
    private String name;
    private int age;

    public static SignUpResponse from(Member member) {
        return SignUpResponse.builder()
                .id(member.getId())
                .name(member.getName())
                .age(member.getAge())
                .build();
    }
}
