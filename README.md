# Devwork Community

Spring Boot 3 + Thymeleaf + Spring Security + JPA 기반 실무형 커뮤니티/게시판 웹 애플리케이션입니다.

## 기술 스택

- **Backend**: Spring Boot 3.x, Spring Data JPA, Spring Security
- **Frontend**: Thymeleaf, Bootstrap 5
- **DB**: MySQL (포트 13306)
- **Build**: Gradle
- **기타**: Lombok, Validation

## 포트

| 용도   | 포트  |
|--------|-------|
| 서버   | 9180  |
| MySQL  | 13306 |

## 구현 기능

1. 회원: 회원가입, 로그인/로그아웃, 내 정보 수정
2. 게시글: 목록(페이징), 상세, 작성, 수정, 삭제
3. 댓글: 댓글 작성/삭제, 대댓글
4. 권한: 본인 글/댓글만 수정·삭제
5. 검색: 제목 또는 작성자 기준 검색
6. 예외 처리: GlobalExceptionHandler, 유효성 검증 메시지

## 실행 방법

### 사전 조건

- Java 17+
- MySQL 8 (로컬 또는 Docker에서 13306 포트로 기동)

### DB 설정

MySQL에 `community` DB 생성 후 `application.yml`의 `spring.datasource` 값을 환경에 맞게 수정하세요.

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:13306/community?...
    username: devwork
    password: devwork_secret
```

### 애플리케이션 실행

```bash
# Gradle로 실행 (로컬에 Gradle 설치된 경우)
gradle bootRun

# 또는 IDE에서 CommunityApplication.main() 실행
```

- 접속: http://localhost:9180

### Docker로 MySQL만 실행

```bash
docker run -d -p 13306:3306 -e MYSQL_ROOT_PASSWORD=devwork_root -e MYSQL_DATABASE=community -e MYSQL_USER=devwork -e MYSQL_PASSWORD=devwork_secret mysql:8
```

## 폴더 구조

```
src/main/java/com/example/community/
├── controller/
├── service/
├── repository/
├── domain/
├── dto/
├── config/
└── exception/

src/main/resources/
├── templates/   # Thymeleaf (layout/, post/, member/, error/)
└── static/       # CSS, JS
```
