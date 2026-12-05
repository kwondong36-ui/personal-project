# Kotoba Note (コトバノート)

일본어 학습 지원 웹 애플리케이션입니다. 단어·한자 검색, 회원 관리, 학습 콘텐츠 관리를 하나의 웹 서비스로 통합했습니다.
Java Servlet/JSP 기반 MVC Model 2 구조로 직접 설계하고 구현했습니다.

## 주요 기능

| 영역 | 내용 |
|------|------|
| 학습 | 단어·한자 검색(문자/의미/읽기 부분 일치), 상세 보기, JLPT 레벨 분류, 메인 화면의 오늘의 단어·한자 |
| 회원 | 회원가입, 로그인, 회원 정보 변경, 탈퇴, 비밀번호 재설정 |
| 운영(관리자) | 단어·한자 등록, 회원 검색, 회원 상태 집계 |
| 정보 공유 | 공지사항 CRUD, 커뮤니티 목록·글쓰기 |

## 기술 스택

- Java 21, Servlet / JSP / JSTL
- Oracle DB, JDBC (`ojdbc8.jar`)
- HTML / CSS / JavaScript, jQuery 1.8.1
- Eclipse (Dynamic Web Project), Apache Tomcat 9.0

## 구조

```
Browser → Servlet Controller → Command → DAO → Oracle DB
JSP/JSTL ← Request 속성 ← DTO ← ResultSet
```

```
src/main/java
├── controller   # URL 요청 분기 (index, word, kanji, member, admin, notice, community)
├── command      # CommonExecute 구현체: 입력 처리 및 결과 설정
├── dao          # SQL 실행, ResultSet → DTO 변환
├── dto          # 데이터 객체
└── common       # CommonExecute, DBConnection
src/main/webapp  # JSP, CSS, JS, 이미지
```

## 실행 방법

1. Eclipse에서 Dynamic Web Project로 import 후 Tomcat 9.0 서버를 설정합니다.
2. `src/main/java/common/DBConnection.java`의 `db_url`, `db_user`, `db_password`를 본인의 Oracle DB 정보로 수정합니다.
3. 필요한 테이블(`member`, `word`, `kanji`, `notice`, `community`)을 생성합니다. (DDL은 포함되어 있지 않습니다.)
4. 서버를 실행하고 `index.jsp`에 접속합니다.

## 참고

- DB 접속 정보는 보안상 placeholder로 대체되어 있습니다.
- 자세한 설계와 구현 내용은 개발 포트폴리오 PDF를 참고하세요.
