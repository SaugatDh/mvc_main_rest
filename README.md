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

## Testing with Postman

For every request above:
1. Choose the HTTP method (`GET`, `POST`, `PUT`, or `DELETE`).
2. Enter the URL (e.g. `http://localhost:8080/api/products`).
3. For **`POST`** and **`PUT`**:
   - Go to the **Body** tab → select **raw** → choose **JSON**.
   - Paste the JSON body shown in the `curl` examples above.
4. Click **Send** and inspect the JSON response and HTTP status code.
