
# React 학습 노트

## 2026-12-22

### JSX와 JavaScript

- JSX는 JavaScript의 문법 확장이다.
- JavaScript는 데이터 처리 및 로직 실행을 담당한다.
- JSX는 화면의 구조와 데이터를 표현한다.
- JSX 내부에서 JavaScript 표현식을 사용하려면 중괄호로 감싸야 한다.
- if문과 for문은 JSX 중괄호 내부에서 직접 사용할 수 없다.

### Template Literal

- 백틱을 이용하여 문자열을 생성한다.
- ${}를 이용하여 문자열 내부에 변수나 표현식을 삽입한다.
- 일반 JavaScript에서는 바깥쪽 중괄호가 필요하지 않다.
- JSX 속성에서 Template Literal을 사용하려면 중괄호로 감싸야 한다.

### Named Import와 Default Import

- Default Export는 파일당 최대 하나만 선언할 수 있다.
- Named Export는 파일당 여러 개 선언할 수 있다.
- Named Import는 중괄호를 사용한다.
- Import 방식은 Export 방식에 따라 결정된다.
