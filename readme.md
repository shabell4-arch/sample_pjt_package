## Sample Project Package
* Spring Boot 기반의 java 프로젝트 구조를 위한 sample package code

## Directory Structure
src/main/java/com/example/pkgstructure
├── common                              # [공통 영역]
│   ├── config                          # 설정 클래스
│   │   └── WebConfig.java
│   └── exception                       # 전역 예외 처리
│       └── GlobalExceptionHandler.java
│
├── modules                             # [비즈니스 도메인 영역]
│   └── user                            # User 도메인
│       │   └── UserController.java     # Controller (HTTP 요청 처리)
│       │   └── UserService.java        # Service (비즈니스 로직 처리)
│       │   └── UserRepository.java     # Repository (DB 접근)
│       │   └── User.java               # Entity (DB 테이블 매핑)
│       │   └── UserDto.java            # DTO (데이터 전송 객체)
│       │   └── scheduler               # Scheduler (Quartz 스케줄러)
│       │       └── UserCleanupJob.java # UserCleanupJob (Quartz 스케줄러)
│
└── Application.java                    # 메인 실행 파일

## 기술환경정보
* DB
  url => jdbc:postgresql://localhost:5432/postgres
  username => postgres
  password => postgres
  기본스키마 => DEV

* WAS
  Java, Spring Boot, Quartz, Logback, gradle, Lombok, mybatis
  각 library의 버전은 비교적 최신 것으로 하고 서로 호환되는 버전으로 설정한다.  
  환경변수는 properties 파일에 저장한다.
  mybatis를 이용하여 db와 연동한다.

## 요구사항
* DB에 접속해서 tb_user 테이블을 읽고 user module아래 java 프로그램 소스를 아래 요구사항을 참고하여 완성해줘
* tb_user 테이블의 구조가 아래 요구사항에 맞지 않으면 테이블 구조를 수정해줘

* 사용자 등록
  - 등록시점이 기록되어야 한다.
  - 사용중인 사용자여부는 기본값 'Y'로 설정
* 사용자 조회
  - 아이디로 조회
  - 이름 일부만 입력해서 조회
  - 사용중인 사용자 조회
* 사용자 수정
  - 아이디는 변경 금지
  - 이름, 사용중인 여부만 변경 가능
  - 누가, 언제 수정했는지 기록해야 한다.
* 사용자 삭제
  - 아이디로 사용여부를 N으로 변경
  - 사용여부 N인 사용자는 수정일로부터 1년이 경과하면 DB에서 완전 삭제
  - DB에서 완전 삭제는 Quartz를 사용하여 1년이 경과하면 DB에서 완전 삭제

**진행상황은 한글로 알려줄것**
**빌드, 실행이 가능하도록 디렉토리구조 및 환경설정을 완료할것**
**모든 사항이 완료된 후 빌드하고 실행할것**