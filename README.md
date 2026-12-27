# mvc_main_rest — Spring Boot REST API

A simple Spring Boot JSON REST API supporting full CRUD for **Categories** and **Products** (with `@ManyToOne` relationship, search by name, and filter by category).

## Tech Stack
- Java 21
- Spring Boot 4.2.1 (Web MVC, Data JPA)
- MariaDB / MySQL

## Running the Project
Make sure `.env` is configured (`DB_URL`, `DB_USERNAME`, `DB_PASSWORD`), then run:

```bash
cd /mnt/Disk2/Projects/Learning/Java/mvc_main_rest
set -a && source .env && set +a && ./mvnw spring-boot:run
```
