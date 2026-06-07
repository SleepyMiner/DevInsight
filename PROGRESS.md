# DevInsight AI — Progress Tracker

## Phase 0: Foundation (Week 1)

### Completed ✓

**Project Setup:**
- [x] Parent `pom.xml` created (Spring Boot 4.0.6, Spring Cloud 2025.1.1, Java 21)
- [x] All module directories created (6 modules)
- [x] Each module has `src/main/java`, `src/main/resources`, `src/test/java`
- [x] `README.md` — GitHub-ready project overview with architecture, setup, roadmap
- [x] `PROGRESS.md` — Progress tracking document

**devinsight-common Library:**
- [x] `devinsight-common/pom.xml` (parent reference, no extra deps)
- [x] `Severity.java` — enum: CRITICAL, MAJOR, MINOR, WARNING
- [x] `IncidentStatus.java` — enum: OPEN, ANALYZING, RESOLVED, CLOSED
- [x] `IncidentDTO.java` — record with all incident fields
- [x] `AnalysisResult.java` — record: rootCause, evidence, suggestedFix, confidence
- [x] `LoginRequest.java` — record: email, password
- [x] `RegisterRequest.java` — record: email, password, role
- [x] `ServiceException.java` — base exception with statusCode
- [x] `NotFoundException.java` — 404 exception
- [x] `UnauthorizedException.java` — 401 exception

### Next Steps (in order)

**1. API Gateway Module** — `api-gateway/`
- Create `api-gateway/pom.xml` (Spring Cloud Gateway, Eureka client)
- Create `GatewayApplication.java` — main class
- Create `GatewayConfig.java` — route configuration (auth, incidents, metrics, ai)
- Create `SecurityConfig.java` — permit auth routes, secure others
- Create `application.yml` — port 8080, route URIs

**2. Auth Service** — `auth-service/`
- Create `auth-service/pom.xml` (Spring Web, Security, JPA, PostgreSQL, JJWT)
- Create `AuthApplication.java` — main class
- Create `User.java` — JPA entity
- Create `RefreshToken.java` — JPA entity
- Create `UserRepository.java` — JPA repository
- Create `JwtUtil.java` — token generation/validation
- Create `AuthService.java` — register, login, refresh logic
- Create `AuthController.java` — REST endpoints
- Create `SecurityConfig.java` — BCrypt, CORS, filter chain
- Create `application.yml` — port 8081, datasource

**3. Podman Compose**
- Create `docker-compose.yml` with PostgreSQL (4 instances), Kafka (KRaft), Kafka UI
- Create init SQL scripts for each DB

**4. CI Pipeline**
- Create `.github/workflows/ci.yml` — build, test, package

### Tech Stack
| Component | Version |
|-----------|---------|
| Java | 26.0.1 (target: 21) |
| Spring Boot | 4.0.6 |
| Spring Cloud | 2025.1.1 |
| Maven | 3.9.11 |
| Podman | 5.8.2 |
| Node.js | 22.22.0 |
| Ollama | 0.24.0 (gemma3:1b) |
| PostgreSQL | 16 (via container) |
| Kafka | 3.7 (via container, KRaft mode) |
