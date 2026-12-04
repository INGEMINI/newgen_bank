# Project Folder & File Mapping Guide (Hinglish)

Ye guide aapko poore **Mini Loan Origination System (LOS)** project ke folders aur files ko aasani se map aur samajhne mein madad karegi. Har Java, JS, aur HTML file ke andar bhi `[Hinglish]` comments add kar diye gaye hain taaki aap har function ka kaam turant samajh sakein.

---

## Top-Level Structure

| Folder / File | Kya Kaam Karta Hai (Hinglish) |
| :--- | :--- |
| `api/` | **Vercel Serverless Backend (Node.js)**: Production deployment (Vercel) ke liye serverless API handler (`index.js`) jo Supabase PostgreSQL se connect hoke saare REST endpoints chalata hai. |
| `public/` | **Frontend Static UI**: Browser mein dikhne wala main web dashboard (`index.html`) jahan se customer onboarding, loan application, review, disbursement aur reports chalte hain. |
| `index.html` | **Root Frontend Entry**: Root level par rakha frontend UI file (Vercel / static hosting ke liye). |
| `src/main/java/com/los/` | **Core Java Backend**: Poora Java 21 enterprise backend yahan rehta hai — config, models, DAOs, business services, background utilities, console app aur local HTTP server. |
| `src/main/resources/` | **Resources & SQL Scripts**: Maven build ke liye `config.properties`, `schema.sql`, aur `reports.sql` files jo JAR ke classpath mein bundle hoti hain. |
| `src/test/java/com/los/` | **Unit & Verification Tests**: JUnit 5 test suite aur end-to-end verification tests jo business rules, EMI/FOIR math, RBAC, aur status transitions verify karte hain. |
| `target/` | **Compiled Build Output (Auto-generated)**: Maven compile aur package ke baad `.class` aur `.jar` files yahan banti hain (ise manually edit nahi karte). |
| `pom.xml` | **Maven Configuration**: Java 21, PostgreSQL JDBC driver, JUnit 5, aur Uber-JAR (`maven-shade-plugin`) build settings. |
| `package.json` / `vercel.json` | **Node & Vercel Config**: Serverless deployment (`api/index.js`) aur Node dependencies (`pg`) ki configuration. |
| `schema.sql` / `reports.sql` | **Database SQL**: PostgreSQL tables/constraints banane (`schema.sql`) aur reporting queries (`reports.sql`) ke liye root SQL files. |
| `config.properties` / `.env` | **Environment & DB Config**: Database URL, credentials, business date aur server port settings. |

---

## Java Source Folders (`src/main/java/com/los/`)

### 1. `config/` — Configuration, DB Connection & Formatting
Is folder mein application startup config, database connectivity aur currency formatting utilities hain:
- `AppConfig.java` — `config.properties` aur environment variables se settings load karta hai (Singleton).
- `DBConnection.java` / `DatabaseConfig.java` — Raw PostgreSQL JDBC connections manage aur validate karta hai.
- `SupabaseClient.java` — Supabase REST/auth configuration aur helper calls handle karta hai.
- `IndianCurrencyFormatter.java` — Numbers ko Indian currency format (`₹ 1,00,000.00`) mein format karta hai.

### 2. `model/` — Data Models, Enums & Custom Exceptions
Is folder mein saari database entities, report DTOs, enums, RBAC context aur custom exceptions hain:
- **Core Entities**: `Customer.java`, `LoanApplication.java`, `Disbursement.java`, `ApplicationHistory.java`, `AppUser.java`, `SystemAlert.java`, `UtilityRun.java`, `NgCoreBanking.java`
- **Enums & RBAC**: `ProductType.java`, `ApplicationStatus.java`, `ActionType.java`, `AlertType.java`, `UtilityResult.java`, `UserRole.java`, `Permission.java`, `UserContext.java`
- **Eligibility & Report DTOs**: `EligibilityResult.java`, `ApplicationRegisterItem.java`, `PipelineSummaryItem.java`, `DisbursementSummaryItem.java`, `OverdueReviewItem.java`, `CustomerWithoutDisbursementItem.java`, `RepeatApplicantItem.java`
- **Custom Exceptions**: `ValidationException.java`, `EntityNotFoundException.java`, `DuplicateEntityException.java`, `InvalidStateTransitionException.java`, `AccessDeniedException.java`, `DataAccessException.java`

### 3. `dao/` — Data Access Objects (Raw JDBC Queries)
Is folder ki classes seedha PostgreSQL database se SQL queries run karke data read/write karti hain:
- `CustomerDAO.java` — Customers table ke CRUD operations aur duplicate mobile check.
- `LoanApplicationDAO.java` — Loan applications create, update, filter aur status transition queries.
- `ApplicationHistoryDAO.java` — Har status change aur action ka audit trail save/fetch karta hai.
- `DisbursementDAO.java` — Approved loans ke disbursement records manage karta hai.
- `AppUserDAO.java` — Application users aur unke roles fetch karta hai.
- `ReportsDAO.java` — Complex SQL joins/aggregations chalakar saare MIS reports generate karta hai.
- `SystemAlertDAO.java` — Overdue ya system alerts ko database mein save/query karta hai.
- `UtilityRunDAO.java` — Background utility jobs ke execution logs track karta hai.
- `NgCoreBankingDAO.java` — Core Banking push records manage karta hai.

### 4. `service/` — Business Logic & Validations
Yahan application ke saare business rules, calculations aur workflow orchestration hote hain:
- `CustomerService.java` — Customer onboarding, age/mobile validation aur lookup.
- `LoanApplicationService.java` — Loan lifecycle (Draft → Submit → Review/Approve/Reject → Disburse) aur audit history orchestrate karta hai.
- `EligibilityRuleEngine.java` — Product limits, age (21–60), minimum income, aur FOIR (<= 50%) rules check karta hai.
- `FinancialCalculationService.java` — EMI formula aur FOIR percentage (`BigDecimal` precision ke saath) calculate karta hai.
- `IdGeneratorService.java` — Unique customer IDs aur loan application numbers generate karta hai.
- `ReportService.java` — `ReportsDAO` ko wrap karke saare reports frontend/console ko deta hai.
- `UtilityService.java` — Background utilities aur alerts se judi service logic.

### 5. `utility/` — Background Jobs & Export Tools
Scheduled aur batch utilities jo monitoring, core banking sync aur CSV export karti hain:
- `OverdueReviewMonitor.java` — 2 din se zyada pending `SUBMITTED` applications dhoondh kar alerts banata hai aur CSV report string deta hai.
- `CoreBankingPushUtility.java` — Disbursed loans ko Core Banking table (`ng_core_banking`) mein push karta hai.
- `BackgroundPipelineScheduler.java` — Background jobs ko periodically schedule/run karta hai.
- `CsvExporter.java` — Data lists ko downloadable CSV format mein export karta hai.

### 6. `web/` — Local Java HTTP Server & REST API
Bina Spring Boot ke pure JDK `HttpServer` par chalne wala local REST server:
- `LosWebServer.java` — HTTP server start/stop karta hai aur port bind karta hai.
- `LosHttpHandler.java` — Saare `/api/...` routes, static files, CORS aur header-based RBAC permissions handle karta hai.
- `JsonUtils.java` — Java objects/lists ko JSON string mein convert karta hai aur incoming JSON body parse karta hai.

### 7. `console/` — Interactive CLI Menu
Terminal/command-line se poora LOS system chalane ke liye:
- `ConsoleMain.java` — Menu-driven console app jahan se customer register, loan apply, review, disburse, reports aur utilities chalaye ja sakte hain.

---

## Test Folder (`src/test/java/com/los/`)

- `ApplicationStatusTest.java` — Loan status transitions (valid aur invalid state changes) test karta hai.
- `EligibilityRuleEngineTest.java` — Personal/Education loan eligibility rules aur rejection reasons verify karta hai.
- `FinancialCalculationServiceTest.java` — EMI aur FOIR calculations ki accuracy test karta hai.
- `IndianCurrencyFormatterTest.java` — Indian Rupee formatting (`₹`) test karta hai.
- `RoleBasedAccessControlTest.java` — Alag-alag user roles (`OFFICER`, `REVIEWER`, `ADMIN`, etc.) ke permissions check karta hai.
- `VerificationSuite.java` — Complete verification suite jo core workflows ko end-to-end check karta hai.
