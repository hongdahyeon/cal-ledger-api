# 📅 CalLedger (가계부 & 캘린더 통합 웹 서비스)

일정 관리와 수입·지출 가계부를 하나의 캘린더 뷰에서 직관적으로 기록하고, 월말 결산 PDF 리포트 및 일정 미리 알림을 제공하는 웹 애플리케이션입니다.

---

## 1. 개발 환경 (Development Environment)

### Backend (`cal-ledger-api`)
* **Language:** Java 21 (LTS)
* **Framework:** Spring Boot 4.x (WebMVC, Data JPA)
* **Database:** H2 Database (개발 단계 인메모리/파일 모드 사용, 추후 PostgreSQL / Oracle 전환 대비)
* **Build Tool:** Gradle
* **Libraries:** Lombok, JUnit 5

### Frontend (`cal-ledger-web`)
* **Runtime:** Node.js (v20.x / v22.x LTS)
* **Framework:** React / Next.js (TypeScript)

### Infrastructure & Tools
* **Version Control:** Git / GitHub
* **IDE:** IntelliJ IDEA, VS Code

---

## 2. 브랜치 전략 및 구성 (Branch Strategy)

### 기본 원칙
* 모든 작업 브랜치는 반드시 **`master`** 브랜치를 기준으로 분기(Checkout)하여 진행합니다.
* 작업 완료 후 Pull Request(PR) 및 코드 리뷰(또는 자체 검증)를 거쳐 `master` 브랜치로 병합(Merge)합니다.

### 브랜치 명명 규칙 (Naming Convention)
```text
YYMMDD-{진행할_기능_영문_카멜케이스}
```

---

## 3. hosts 파일 설정

로컬 환경에서 도메인 기반으로 백엔드 API 서버에 접근하기 위해 운영체제의 `hosts` 파일에 아래 내용을 추가합니다.

### 설정 내용
```text
{본인 IP} cal-ledger
```
*(예: `127.0.0.1 cal-ledger`)*

### OS별 hosts 파일 경로
* **Windows:** `C:\Windows\System32\drivers\etc\hosts` (관리자 권한으로 실행 후 편집)
* **macOS / Linux:** `/etc/hosts` (`sudo vi /etc/hosts` 등으로 편집)

### 접속 안내
* 위 설정을 완료하면 로컬 환경에서 **`http://cal-ledger:8081/api`** 경로로 접속할 수 있습니다.

----

## 4. 프로젝트 구조
```
com.dahyun.cal_ledger_api
├── config/                          # Configuration classes (SwaggerConfig, QuerydslConfig, DB config, etc.)
├── controller/                      # REST API endpoints
├── dto/                             # Request / Response DTOs
├── entity/                          # JPA entities
│   └── common/                      # Common auditing interface and @MappedSuperclass base entity
├── repository/                      # Spring Data JPA & QueryDSL custom interfaces
│   └── impl/                        # QueryDSL custom repository implementations
└── service/                         # Business logic interfaces
    └── impl/                        # Business logic implementations
```