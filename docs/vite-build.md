
# Vite Build 학습 노트

작성일: 2026-12-31

## 1. Build란?

- 개발 소스 코드를 실행 및 배포 가능한 결과물로 변환하는 과정이다.
- Vite는 JSX 변환, 번들링, 경량화, Tree Shaking 등을 수행한다.

## 2. dist 폴더

- dist는 Distribution의 줄임말이다.
- 운영 환경에 배포하기 위한 Build 결과물이 저장된다.
- HTML, JavaScript, CSS 등의 파일이 생성된다.
- 소스 코드가 변경되면 다시 Build해야 한다.
- 원본 소스가 존재한다면 삭제 후 재생성할 수 있다.

## 3. Build 결과물 생성 방식

- 기본적으로 기존 dist 내부의 결과물을 삭제한다.
- 이후 새로운 Build 결과물을 생성한다.
- 이전 Build 결과물이 계속 누적되지 않는다.
- emptyOutDir 옵션을 통해 삭제 여부를 제어할 수 있다.

## 4. Build 최적화 개념

| 개념 | 설명 |
|---|---|
| Transpilation | JSX 등을 JavaScript로 변환 |
| Bundling | 여러 모듈을 배포용 파일로 구성 |
| Minification | 파일 크기 경량화 |
| Tree Shaking | 사용하지 않는 코드 제거 |
| Hashing | 파일명 해시를 통한 캐시 관리 |

## 5. npm 주요 명령어

| 명령어 | 설명 |
|---|---|
| npm.cmd run dev | 개발 서버 실행 |
| npm.cmd run lint | 코드 규칙 검사 |
| npm.cmd run build | 배포용 결과물 생성 |
| npm.cmd run preview | Build 결과물 미리보기 |

## 6. 프로젝트 실행 경로

- npm 명령어는 frontend 폴더에서 실행한다.
- Gradle 명령어는 backend 폴더에서 실행한다.
- Git 명령어는 프로젝트 최상위 경로에서 실행하는 것을 권장한다.
- package.json이 없는 경로에서 npm run build를 실행하면 ENOENT 오류가 발생할 수 있다.
- 프로젝트 최상위 경로에서는 npm.cmd --prefix frontend run build 명령어를 사용할 수 있다.

## 7. Git 관리

- dist는 자동 생성되는 Build 결과물이다.
- 원본 소스로 재생성할 수 있으므로 Git 관리 대상에서 제외한다.
- .gitignore에 frontend/dist/를 등록한다.

## 8. 개발 환경과 Build 미리보기

| 포트 | 용도 |
|---|---|
| 5173 | Vite 개발 서버 기본 포트 |
| 4173 | Vite Preview 기본 포트 |
| 8080 | Spring Boot 백엔드 서버 포트 |
