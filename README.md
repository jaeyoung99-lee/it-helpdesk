# IT Help Desk

IT 문의·장애 관리 시스템

## 1. 프로젝트 소개

사내 IT 문의 및 장애를 등록하고 담당자 배정, 처리 상태, 처리 이력을 관리하는 웹 애플리케이션입니다.

Spring Boot와 React를 활용한 Full Stack 웹 개발 학습을 목적으로 진행하는 개인 프로젝트입니다.

## 2. 기술 스택

| 구분 | 기술 |
|---|---|
| Backend | Java 21, Spring Boot, Spring Data JPA |
| Frontend | React, JavaScript, Vite |
| Database | PostgreSQL |
| Build Tool | Gradle, npm |
| IDE | IntelliJ IDEA, Visual Studio Code |
| API Test | Postman |
| Version Control | Git, GitHub |

## 3. 프로젝트 구조

```text
it-helpdesk
├── backend
├── frontend
├── .gitignore
└── README.md
```

- backend: Spring Boot REST API 서버
- frontend: React 웹 애플리케이션

## 4. 주요 기능

- IT 문의·장애 등록
- 문의·장애 목록 및 상세 조회
- 문의·장애 수정 및 삭제
- 제목 검색
- 상태 및 유형별 조회
- 담당자 배정
- 처리 상태 관리
- 변경 이력 관리
- 대시보드

## 5. 개발 진행 상황

| STEP | 개발 내용 | 상태 |
|---|---|---|
| 01 | PostgreSQL 설치 및 DB 생성 | 완료 |
| 02 | Java JDK 및 개발 도구 설치 | 완료 |
| 03 | Spring Boot 프로젝트 생성 | 완료 |
| 04 | PostgreSQL 연동 | 완료 |
| 05 | Entity 및 테이블 설계 | 완료 |
| 06 | Repository 구현 | 완료 |
| 07 | Service 구현 | 완료 |
| 08 | Controller 및 REST API 구현 | 완료 |
| 09 | Postman API 테스트 | 완료 |
| 10 | Node.js 및 React 개발 환경 구축 | 완료 |
| 11 | 공통 레이아웃 및 메뉴 구현 | 진행 중 |
| 12 | 문의·장애 목록 구현 | 예정 |
| 13 | 신규 등록 및 상세 화면 구현 | 예정 |
| 14 | 프론트엔드와 백엔드 연동 | 예정 |
| 15 | 담당자·상태·이력 관리 구현 | 예정 |
| 16 | 대시보드 및 통합 테스트 | 예정 |

## 6. 실행 방법

### Database

- PostgreSQL 실행
- Database: it_helpdesk
- DB_PASSWORD 환경변수 설정

### Backend

IntelliJ IDEA에서 BackendApplication을 실행합니다.

또는 backend 디렉터리에서 다음 명령어를 실행합니다.

```powershell
.\gradlew.bat bootRun
```

### Frontend

frontend 디렉터리에서 다음 명령어를 실행합니다.

```powershell
npm.cmd install
npm.cmd run dev
```

## 7. 접속 주소

| 구분 | URL |
|---|---|
| Frontend | http://localhost:5173 |
| Backend | http://localhost:8080 |
| REST API | http://localhost:8080/api/tickets |

## 8. 개발 이력 관리

기능 및 개발 단계별로 Git Commit을 생성하고 GitHub를 통해 변경 이력을 관리합니다.