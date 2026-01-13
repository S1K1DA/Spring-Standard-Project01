package com.example.spring_standard_01.repository;

import com.example.spring_standard_01.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MemberRepository extends JpaRepository<Member, Long> {

    // 이름 중복 체크용
    Optional<Member> findByName(String name);

    // 이름 존재 여부
    boolean existsByName(String name);
}
