package com.example.spring_standard_01.service;

import com.example.spring_standard_01.dto.request.SignUpRequest;
import com.example.spring_standard_01.dto.response.SignUpResponse;
import com.example.spring_standard_01.entity.Member;
import com.example.spring_standard_01.exception.CustomException;
import com.example.spring_standard_01.exception.ErrorCode;
import com.example.spring_standard_01.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class MemberService {

    private static final int MAX_MEMBER = 10;
    private final MemberRepository memberRepository;

    public SignUpResponse signUp(SignUpRequest request) {

        long memberCount = memberRepository.count();
        if (memberCount >= MAX_MEMBER) {
            throw new CustomException(ErrorCode.USER_LIMIT_EXCEEDED);
        }

        // 이름 중복 체크
        if (memberRepository.existsByName(request.getName())) {
            throw new CustomException(ErrorCode.DUPLICATE_NAME);
        }

        // 엔티티 생성 및 저장
        Member member = new Member(request.getName(), request.getAge());
        Member savedMember = memberRepository.save(member);

        // 응답 DTO 변환
        return SignUpResponse.from(savedMember);
    }

    @Transactional(readOnly = true)
    public void checkDuplicateName(String name) {

        // 이름 유효성 검사
        if (name == null || name.trim().length() < 2) {
            throw new CustomException(ErrorCode.INVALID_NAME);
        }

        // 이름 중복 체크
        if (memberRepository.existsByName(name)) {
            throw new CustomException(ErrorCode.DUPLICATE_NAME);
        }
    }
}
