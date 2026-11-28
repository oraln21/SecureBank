
<div align="center">

# SecureBank

### Secure Digital Banking Simulation Platform

Security. Reliability. Engineering.

![Java](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?logo=springboot&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?logo=apachemaven)
![Status](https://img.shields.io/badge/Status-In_Development-blue)

</div>

---

## Overview

SecureBank is an independent software engineering portfolio
project focused on developing a secure digital banking
simulation platform.

The project aims to demonstrate practical experience in
backend development, database management, authentication,
authorisation, transaction integrity and automated testing.

SecureBank is an educational simulation. It does not process
real money or connect to real banking systems.

## Project Objectives

- Develop a maintainable Java and Spring Boot backend.
- Design a relational PostgreSQL database.
- Implement secure authentication and authorisation.
- Simulate bank accounts and financial transactions.
- Ensure transaction consistency and integrity.
- Implement audit logging and transaction history.
- Develop a responsive banking dashboard.
- Establish automated testing and continuous integration.
- Containerise and deploy the application.

## Technology Stack

| Technology | Purpose | Status |
| --- | --- | --- |
| Java 21 | Backend development | Implemented |
| Spring Boot | REST API framework | Implemented |
| Maven Wrapper | Build management | Implemented |
| JUnit | Automated testing | Implemented |
| Spring Boot Actuator | Application monitoring | Implemented |
| PostgreSQL | Relational database | Planned |
| Spring Security | Authentication and authorisation | Planned |
| React | User interface | Planned |
| TypeScript | Frontend development | Planned |
| Docker | Containerisation | Planned |
| GitHub Actions | Continuous integration | Planned |
| Playwright | Browser testing | Planned |

## Current Architecture

```mermaid
flowchart LR
    A[Client] --> B[Spring Boot REST API]
    B --> C[Home Controller]
    C --> D[JSON Response]
    B --> E[Actuator Health Check]
```

## Target Architecture

```mermaid
flowchart TD
    A[React Banking Dashboard] --> B[Spring Boot API]
    B --> C[Authentication and Authorisation]
    C --> D[Banking Service Layer]
    D --> E[Account Management]
    D --> F[Transaction Management]
    D --> G[Audit Logging]
    E --> H[PostgreSQL Database]
    F --> H
    G --> H
```

The target architecture represents planned functionality
and will evolve throughout development.

## Current API Endpoints

| Method | Endpoint | Description |
| --- | --- | --- |
| GET | / | Application information |
| GET | /actuator/health | Application health status |

## Local Installation

### Prerequisites

- Java 21
- Git
- Internet connection for dependency downloads

Maven Wrapper is included in the project.

### Clone the Repository

```bash
git clone https://github.com/oraln21/SecureBank.git
cd SecureBank
```

### Build and Test

```bash
chmod +x mvnw
./mvnw clean test
```

### Run the Application

```bash
./mvnw spring-boot:run
```

### Local API

- Application: http://localhost:8080/
- Health check: http://localhost:8080/actuator/health

## Testing Strategy

The project follows an incremental testing approach.

Current testing includes controller unit tests and
Spring Boot application context validation.

Future testing will include:

- Service layer unit tests.
- Database integration tests.
- Authentication and authorisation tests.
- Transaction integrity tests.
- Concurrency and duplicate transaction tests.
- API integration tests.
- End-to-end browser tests.

## Security Principles

Security will be integrated throughout the development
lifecycle.

Planned security controls include:

- Secure password hashing.
- Role-based access control.
- Server-side input validation.
- Account ownership verification.
- Protection against duplicate transactions.
- Atomic financial transactions.
- Secure configuration management.
- Audit logging.
- Automated security testing.

## Development Roadmap

### Phase 1 — Project Foundation

- [x] Project planning
- [x] Java development environment
- [x] Spring Boot initialisation
- [x] Maven Wrapper
- [x] Initial REST API
- [x] Actuator health endpoint
- [x] Initial automated testing
- [ ] GitHub continuous integration

### Phase 2 — Core Banking System

- [ ] PostgreSQL database integration
- [ ] Database schema and migrations
- [ ] User registration
- [ ] Authentication and authorisation
- [ ] Bank account management
- [ ] Simulated money transfers
- [ ] Double-entry ledger
- [ ] Transaction history
- [ ] Audit logging

### Phase 3 — Frontend Development

- [ ] React and TypeScript setup
- [ ] Banking dashboard
- [ ] Account overview
- [ ] Transfer interface
- [ ] Transaction analytics
- [ ] Responsive design
- [ ] Accessibility testing

### Phase 4 — Professional Delivery

- [ ] Integration testing
- [ ] Security testing
- [ ] Docker containerisation
- [ ] Cloud deployment
- [ ] Live demonstration
- [ ] Final documentation
- [ ] Official v1.0.0 release

## Disclaimer

SecureBank is a software engineering demonstration,
not a licensed banking service.

All accounts, balances and financial transactions are
simulated. No real financial or banking information
should be entered into the application.

## Author

**Nilay Oral**

Computer Science — Software Engineering Student

Artificial Intelligence | Software Engineering | FinTech

[GitHub Profile](https://github.com/oraln21)

---

<div align="center">

**SecureBank**

Engineering secure and reliable software, one feature at a time.

</div>
## License

This project is licensed under the MIT License.

See the [LICENSE](LICENSE) file for details.