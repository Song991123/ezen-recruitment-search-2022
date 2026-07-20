# EZEN 채용 알선 검색 시스템

> 학원에 흩어져 있던 취업 알선 자료를 관리자가 등록하고, 수강생이 조건별로 검색할 수 있도록 만든 Java/JSP 팀 프로젝트입니다.

![Java](https://img.shields.io/badge/Java_8-ED8B00?logo=openjdk&logoColor=white)
![JSP](https://img.shields.io/badge/JSP-2.3-007396)
![MySQL](https://img.shields.io/badge/MySQL_8-4479A1?logo=mysql&logoColor=white)
![jQuery](https://img.shields.io/badge/jQuery_3.6-0769AD?logo=jquery&logoColor=white)

![상세 검색 화면](assets/detailed-search.png)

## 🧭 프로젝트 한눈에 보기

| 항목 | 내용 |
|---|---|
| 개발 기간 | 2022.09.13 - 2022.10.14 (5주) |
| 개발 형태 | 4인 팀 프로젝트 |
| 주요 사용자 | 학원 관리자, 수강생 |
| 담당 | 기획, 화면 설계·편집, CSS 설계, 요구사항 분석·설계 문서, 유스케이스·시퀀스 다이어그램, 회의록·발표자료 |
| 현재 상태 | 당시 최종 소스와 발표 화면을 보존한 포트폴리오 아카이브 |

## 🔗 주요 링크

| 구분 | 링크 |
|---|---|
| 프로젝트 협업 문서 | [Notion에서 보기](https://ezendteam.notion.site/1-eb091c042103469b81faef56a5fab976) |
| 최종 발표자료 | [PDF로 보기](project-presentation.pdf) |
| Java 소스 | [`src/java`](src/java) |
| JSP·화면 소스 | [`src/webapp`](src/webapp) |

## 💡 왜 만들었나

기존 취업 알선 자료는 양이 많고 분류가 일정하지 않아, 관리자는 자료를 갱신하기 어렵고 수강생은 자신에게 맞는 공고를 찾기 어려웠습니다. 업체와 구인 정보를 데이터베이스로 구조화하고, 등록·검색·추천·슬라이드 보기까지 하나의 흐름으로 연결했습니다.

## ✨ 핵심 기능

| 기능 | 구현 내용 |
|---|---|
| 업체·구인 관리 | 업체와 채용 공고의 등록, 조회, 수정, 삭제 흐름 구성 |
| 입력값 검증 | 사업자번호 형식·중복 확인과 업체 확인 후 구인 등록 |
| 상세 검색 | 직무, 지역, 급여, 경력, 학력, 자격증, 추천 여부를 조합해 검색 |
| 슬라이드 모드 | 선택한 조건에 맞는 채용 공고를 순차적으로 표시 |
| 관리자·수강생 화면 | 관리 기능과 열람 기능을 사용자 역할에 맞춰 분리 |

## 🙋 담당 영역

- 요구사항 분석서와 프로젝트 설계서를 작성하고 유스케이스·시퀀스 다이어그램으로 기능 흐름을 정리했습니다.
- 관리자와 수강생 화면의 구조를 설계하고 HTML/CSS 편집에 참여했습니다.
- 기능 체크리스트, 회의록, 발표자료를 통해 구현 범위와 진행 상황을 관리했습니다.

## 🖼️ 화면

### 관리자 로그인

![관리자 로그인](assets/admin-login.png)

### 구인 등록

업체 확인, 경력·학력·근무 조건, 추천 여부를 한 화면에서 입력하도록 구성했습니다.

![구인 등록](assets/job-registration.png)

### 슬라이드 모드

![슬라이드 모드](assets/slide-mode.png)

## 🏗️ 시스템 구조

```mermaid
flowchart LR
    Admin["학원 관리자"] --> JSP["JSP / jQuery / Ajax"]
    Student["수강생"] --> JSP
    JSP --> Java["Java DTO / VO / DBManager"]
    Java --> MySQL["MySQL"]
```

## 🛠️ 기술 스택

| 영역 | 기술 | 사용 목적 |
|---|---|---|
| 화면 | HTML5, CSS3, JavaScript, jQuery | 관리자·수강생 화면과 동적 입력·검색 처리 |
| 서버 | Java 8, JSP 2.3, Apache Tomcat 8.5 | 요청 처리와 화면 렌더링 |
| 데이터 | MySQL 8 | 업체·구인·계정 정보 구조화 |
| 협업·설계 | GitHub, SVN, Notion, StarUML, exERD | 형상 관리와 요구사항·DB·흐름 설계 |

## 🔎 공개 범위

현재 운영 서버와 당시 데이터베이스는 포함하지 않았습니다. 저장소의 DB 연결값은 환경 변수 방식으로 교체했으며, 화면 소스·Java 소스·최종 발표자료만 공개합니다. 교육 과정에서 제작한 팀 프로젝트 기록으로 별도 오픈소스 라이선스를 부여하지 않습니다.

