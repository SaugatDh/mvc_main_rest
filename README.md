# mvc_main_rest — Spring Boot REST API

A pure JSON REST API converted from the Thymeleaf/MVC project (`MVC-main-project`).  
Supports full CRUD for **Categories** and **Products** (with `@ManyToOne` relationship, search by name, and filter by category).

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

Base URL: `http://localhost:8080`

---

## Testing with `curl`

### 1. Categories (`/api/categories`)

**List all categories** (`GET`)
```bash
curl http://localhost:8080/api/categories
```

**Get a single category by ID** (`GET`)
```bash
curl http://localhost:8080/api/categories/1
```

**Create a category** (`POST`)
```bash
curl -X POST http://localhost:8080/api/categories \
  -H "Content-Type: application/json" \
  -d '{"name":"Electronics"}'
```

**Update a category** (`PUT`)
```bash
curl -X PUT http://localhost:8080/api/categories/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Fruits & Fresh"}'
```

**Delete a category** (`DELETE`)
```bash
curl -X DELETE http://localhost:8080/api/categories/2
```

---

### 2. Products (`/api/products`)

**List all products** (`GET`)
```bash
curl http://localhost:8080/api/products
```

**Get a single product by ID** (`GET`)
```bash
curl http://localhost:8080/api/products/3
```

**Search products by name** (`GET` with `?keyword=`)
```bash
curl "http://localhost:8080/api/products?keyword=mango"
```

**Filter products by category** (`GET` with `?categoryId=`)
```bash
curl "http://localhost:8080/api/products?categoryId=1"
```

**Search + filter by category together** (`GET`)
```bash
curl "http://localhost:8080/api/products?keyword=mango&categoryId=1"
```

**Create a product** (`POST`)
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Apple",
    "description": "Mustang Apple",
    "price": 350.0,
    "stock": 50,
    "category": { "id": 1 }
  }'
```

**Update a product** (`PUT`)
```bash
curl -X PUT http://localhost:8080/api/products/3 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Mango",
    "description": "Sweet Nepali Mango",
    "price": 220.0,
    "stock": 80,
    "category": { "id": 1 }
  }'
```

**Delete a product** (`DELETE`)
```bash
curl -X DELETE http://localhost:8080/api/products/3
```

---

## Testing with Postman

For every request above:
1. Choose the HTTP method (`GET`, `POST`, `PUT`, or `DELETE`).
2. Enter the URL (e.g. `http://localhost:8080/api/products`).
3. For **`POST`** and **`PUT`**:
   - Go to the **Body** tab → select **raw** → choose **JSON**.
   - Paste the JSON body shown in the `curl` examples above.
4. Click **Send** and inspect the JSON response and HTTP status code.

| Thymeleaf Feature | REST API Equivalent |
|---|---|
| `GET /categories` | `GET /api/categories` |
| `GET /categories/new` + `POST /categories` | `POST /api/categories` (JSON body) |
| `GET /categories/edit/{id}` + `POST /categories` | `GET /api/categories/{id}` & `PUT /api/categories/{id}` |
| `GET /categories/delete/{id}` | `DELETE /api/categories/{id}` |
| `GET /products` | `GET /api/products` |
| `GET /products?keyword=&categoryId=` | `GET /api/products?keyword=&categoryId=` |
| `GET /products/new` + `POST /products` | `POST /api/products` (JSON body) |
| `GET /products/edit/{id}` + `POST /products` | `GET /api/products/{id}` & `PUT /api/products/{id}` |
| `GET /products/delete/{id}` | `DELETE /api/products/{id}` |
