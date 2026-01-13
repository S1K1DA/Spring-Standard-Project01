package com.example.spring_standard_01.controller;

import com.example.spring_standard_01.dto.request.SignUpRequest;
import com.example.spring_standard_01.dto.response.SignUpResponse;
import com.example.spring_standard_01.service.MemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    /**
     * 회원가입
     */
    @PostMapping("/sign-up")
    public ResponseEntity<SignUpResponse> signUp(@Valid @RequestBody SignUpRequest request) {
        return ResponseEntity.ok(memberService.signUp(request));
    }

    /**
     * 이름 중복 체크
     */
    @GetMapping("/check")
    public ResponseEntity<String> checkDuplicateName(@RequestParam String name) {
        memberService.checkDuplicateName(name);
        return ResponseEntity.ok("사용 가능한 이름입니다.");
    }
}
