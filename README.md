# MSA , K8S 학습을 위한 프로젝트
Spring Boot, Spring Cloud Circuit Breaker, Docker, Kubernetes를 사용해서
간단한 MSA 구조를 직접 설계, 구현해보는 학습용 레포지토리 

---

## 학습 목표

### 1 모노레포 기반 MSA 설계 감 잡기
- 하나의 레포 안에 여러 Spring Boot 애플리케이션을 **멀티 모듈(monorepo)** 로 구성
- 공통 설정/의존성은 루트 Gradle에 두고, 각 서비스는 필요한 스타터만 가져가도록 설계
- 서비스별 역할을 명확히 분리

### 2. Resilience 패턴 이해 및 적용
- **Resilience4j + Spring Cloud CircuitBreaker**로 다음 패턴들을 직접 적용해보기
    - Circuit Breaker
    - Retry
    - TimeLimiter (timeout)

### 3. 컨테이너 & 쿠버네티스 기본 흐름 익히기
- Spring Boot 애플리케이션을 **Docker 이미지**로 빌드하고 `docker-compose`로 여러 서비스 실행
- Kubernetes를 사용해
    - Deployment / Service / Ingress 기초 개념 체험
    - liveness/readiness probe와 Spring Boot Actuator 연동
    - Service 이름 기반 서비스 디스커버리 경험