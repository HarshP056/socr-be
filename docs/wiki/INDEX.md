# SOCR-BE Code Wiki

> **Auto-generated code-level documentation** for the SmartDocs OCR Backend (`socr-be`).
> Generated on: 2026-03-31

## Table of Contents

- [Architecture Overview](./01-architecture-overview.md)
- [Package Index](./02-package-index.md)
- [REST API Endpoints](./03-rest-api-endpoints.md)
- [Service Dependency Map](./04-service-dependency-map.md)
- [Data Models & MongoDB Collections](./05-data-models.md)
- [Component Inventory](./06-component-inventory.md)
- [Security & Authentication](./07-security-authentication.md)
- [Scheduled Jobs & Background Processing](./08-scheduled-jobs.md)
- [Class Reference by Package](./09-class-reference/)

## Quick Stats

| Metric | Count |
|--------|-------|
| Total Java Files | 686 |
| Total Packages | 47 |
| REST Controllers | 52 |
| Services | 109 |
| MongoDB Document Models | 99 |
| Repositories | 72 |
| DAOs | 21 |
| DTOs | 241 |
| Enums | 3 |
| Interfaces | 74 |

## Technology Stack

| Technology | Version / Detail |
|------------|-----------------|
| Java | 17 |
| Spring Boot | 3.2.0 |
| Database | MongoDB (dual-database: SOCR + S1) |
| Authentication | JWT (jjwt 0.9.0) |
| OCR Engine | Azure Form Recognizer (MDI) |
| AI Integration | Azure OpenAI (GPT completions, embeddings) |
| PDF Processing | Apache PDFBox 3.0.0 |
| Build Tool | Maven |
| XML Processing | JAXB |
| Email Processing | Jakarta Mail |
| File Transfer | JSch (SFTP), jCIFS (SMB) |
