> # 스프링 스탠다드반 프로젝트 01

### 스파르타 내일배움캠프 Spring 백엔드 2기
### 3조 정은식

---

> ## 요약

[요구사항]

- 회원가입 기능 (POST "/api/sign-up") → `@RequestBody` 활용
    - 이름이 비어 있거나 2글자 미만일 경우 정상적인 회원가입이 되지 않아야 함
    - 나이가 18세 미만인 경우 회원가입이 제한되어야 함
    - 가입된 회원이 10명을 초과할 경우 회원가입이 제한되어야 함
- 사용자의 이름을 통해 이미 동일한 이름으로 회원가입되어 있는지를 확인할 수 있다 (GET "/api/check")
  → `@RequestParam` 활용
    - 동일한 이름이 존재하면: "이미 회원가입된 이름입니다." 반환
    - 동일한 이름이 존재하지 않으면: "사용 가능한 이름입니다." 반환
    - 이름이 비어 있거나 2글자 미만일 경우: 예외 발생
 
---
 
> ## 실습 목표
> 
- `@Valid`를 활용한 입력값 검증
- `@RestControllerAdvice`를 활용한 전역 예외 처리 구성
- 도메인 조건 기반 커스텀 예외 정의 및 적용
- 검증 실패 시 `ErrorResponse` 형식으로 응답 반환

---

> ## 프로젝트 구조

<img width="200" height="430" alt="image" src="https://github.com/user-attachments/assets/b9782ef9-cf70-4fc4-9259-7dce6659eea9" />

---


> ## Postman 테스트

- 정상적인 회원가입
<img width="2456" height="1024" alt="image" src="https://github.com/user-attachments/assets/237efdd8-e2df-490d-948f-4bb4b31efbaa" />

- 이름 유효성 검사 불통과
<img width="2383" height="973" alt="image" src="https://github.com/user-attachments/assets/d8e1f052-85d8-4bbc-a808-2acc9aa2c505" />

- 나이 유효성 검사 불통과
<img width="2375" height="971" alt="image" src="https://github.com/user-attachments/assets/75248281-d46b-4df8-8689-75989f843bc2" />

- 이름 중복 가입
<img width="2387" height="963" alt="image" src="https://github.com/user-attachments/assets/356e6cfb-d2fb-4e41-8e90-cb4e9b0db5f2" />

- 최대인원 가입후 회원가입
<img width="2381" height="923" alt="image" src="https://github.com/user-attachments/assets/2cf0b78a-a9a6-4499-a358-6c3c143b34b2" />

- 이름 중복 체크 API(중복)
<img width="2401" height="999" alt="image" src="https://github.com/user-attachments/assets/528382a0-aae5-4753-8b4e-12a9dc75c19c" />

- 이름 중복 체크 API(NO중복)
<img width="2414" height="957" alt="image" src="https://github.com/user-attachments/assets/75de3518-82a2-4c33-8af9-5b95006e7f75" />

- 이름 유효성
<img width="2437" height="1017" alt="image" src="https://github.com/user-attachments/assets/2bf26270-c151-43e0-befa-8250bd579c37" />




---

## 설치 방법

* 프로젝트 클론
  * git clone https://github.com/S1K1DA/Ch3-Spring-project02.git
  * Ch3-Spring-project02
 
* 개발 환경
  * Java : 17
  * Spring Boot : 3.x
  * Build Tool : Gradle
  * Database : MySQL
  * ORM : Spring Data JPA
 
---


🔥 그럼 20000 입니다!🔥
