# 📝 Blog Platform REST API

A full-featured Blog Platform REST API built with **Spring Boot 3**, **Spring Security**, **JWT Authentication**, and **MySQL**.

---

## 🚀 Tech Stack

| Layer | Technology |
|---|---|
| Framework | Spring Boot 3.2 |
| Language | Java 17 |
| Security | Spring Security + JWT |
| Database | MySQL |
| ORM | Spring Data JPA + Hibernate |
| Build Tool | Maven |
| API Docs | Swagger / OpenAPI 3 |
| Testing | JUnit 5 + Mockito |

---

## 📁 Project Structure

```
src/main/java/com/blogapp/
├── controller/       # REST API endpoints
├── service/          # Business logic
├── repository/       # Database queries (JPA)
├── model/            # JPA Entities
├── dto/              # Request/Response objects
├── security/         # JWT filter & UserDetailsService
├── config/           # Security & Swagger config
└── exception/        # Custom exceptions & global handler
```

---

## ⚙️ Setup Instructions

### 1. Prerequisites
- Java 17+
- Maven 3.8+
- MySQL 8.0+

### 2. Create MySQL Database
```sql
CREATE DATABASE blogdb;
```

### 3. Configure application.properties
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

### 4. Run the Application
```bash
mvn spring-boot:run
```

The app starts on `http://localhost:8080`

---

## 📚 API Endpoints

### Auth
| Method | URL | Description | Auth Required |
|---|---|---|---|
| POST | `/api/auth/register` | Register new user | No |
| POST | `/api/auth/login` | Login & get JWT token | No |

### Posts
| Method | URL | Description | Auth Required |
|---|---|---|---|
| GET | `/api/posts` | Get all posts (paginated) | No |
| GET | `/api/posts/{id}` | Get post by ID | No |
| GET | `/api/posts/search?keyword=` | Search posts | No |
| GET | `/api/posts/category/{id}` | Posts by category | No |
| POST | `/api/posts` | Create a post | ✅ Yes |
| PUT | `/api/posts/{id}` | Update a post | ✅ Yes |
| DELETE | `/api/posts/{id}` | Delete a post | ✅ Yes |

### Comments
| Method | URL | Description | Auth Required |
|---|---|---|---|
| GET | `/api/posts/{postId}/comments` | Get post comments | No |
| POST | `/api/posts/{postId}/comments` | Add a comment | ✅ Yes |
| DELETE | `/api/comments/{commentId}` | Delete a comment | ✅ Yes |

### Categories
| Method | URL | Description | Auth Required |
|---|---|---|---|
| GET | `/api/categories` | Get all categories | No |
| GET | `/api/categories/{id}` | Get category by ID | No |
| POST | `/api/categories` | Create category | ✅ Yes |
| DELETE | `/api/categories/{id}` | Delete category | ✅ Yes |

---

## 🔐 Authentication

This API uses **JWT Bearer Token** authentication.

1. Register or Login to get a token
2. Add the token to your requests:
   ```
   Authorization: Bearer <your_token_here>
   ```

---

## 📖 Swagger UI

Once running, visit:  
👉 `http://localhost:8080/swagger-ui.html`

You can test all endpoints directly from the browser.

---

## 🧪 Running Tests

```bash
mvn test
```

---

## 🌐 Deploy to Railway (Free Hosting)

1. Push project to GitHub
2. Go to [railway.app](https://railway.app) and connect your repo
3. Add a MySQL plugin
4. Set environment variables for DB credentials
5. Deploy!

---

## 💡 Features

- ✅ JWT Authentication & Authorization
- ✅ CRUD for Posts, Comments, Categories
- ✅ Pagination & Search
- ✅ Input Validation
- ✅ Global Exception Handling
- ✅ Swagger API Documentation
- ✅ Unit Tests with Mockito
