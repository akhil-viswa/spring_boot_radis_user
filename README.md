# Spring Boot Redis + MySQL + HikariCP Example

This project demonstrates a **Spring Boot application** using **Redis as a cache layer** and **MySQL as the primary database**, following the **Cache-Aside (Lazy Loading) pattern**.

---

## 🚀 Tech Stack

* **Java 17**
* **Spring Boot 3.2.x**
* **Spring Data JPA (Hibernate)**
* **MySQL** (Primary DB)
* **Redis** (Cache)
* **HikariCP** (JDBC Connection Pool – default in Spring Boot)
* **Lombok**
* **Maven**

---

## 🧠 Architecture (Cache-Aside Pattern)

```
Client
  |
  v
Spring Boot API
  |
  |--> Redis (Cache)  ----> HIT  -> Return data
  |
  |--> MISS -> MySQL DB -> Save to Redis -> Return data
```

* Redis is checked **first**
* If data is **not present**, MySQL is queried
* Result is **cached in Redis** for future requests

---

## 📁 Project Structure

```
src/main/java/com/spring/redis/sample
 ├── SampleApplication.java
 ├── config
 │    └── RedisConfig.java
 ├── controller
 │    └── UserController.java
 ├── entity
 │    └── User.java
 ├── repository
 │    └── UserRepository.java
 └── service
      └── UserService.java
```

---

## ⚙️ Prerequisites

Make sure you have the following installed:

* **JDK 17**
* **Maven 3.9+**
* **MySQL 8+**
* **Redis** (local or Docker)
* **Git**

---

## 🗄️ MySQL Setup

Create database:

```sql
CREATE DATABASE testdb;
```

Update credentials in `application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/testdb
    username: root
    password: root
```

---

## 🔴 Redis Setup (Local)

### Option 1: Using Docker (Recommended)

```bash
docker run -d --name redis-local -p 6379:6379 redis
```

### Option 2: Native Redis

```bash
redis-server
```

Verify Redis:

```bash
redis-cli ping
```

Expected output:

```
PONG
```

---

## ▶️ Run the Application

```bash
mvn clean install
mvn spring-boot:run
```

Or run directly from IntelliJ.

Application will start on:

```
http://localhost:8081
```

---

## 📌 REST APIs

### ➕ Create User

```
POST /users
```

Request Body:

```json
{
  "name": "Akhil",
  "email": "akhil@gmail.com"
}
```

---

### 📄 Get User by ID

```
GET /users/{uuid}
```

* First call → MySQL
* Next calls → Redis

---

### ❌ Delete User

```
DELETE /users/{uuid}
```

---

## 🔍 Verify Data in Redis (CMD)

```bash
redis-cli
```

List all keys:

```bash
KEYS *
```

Get cached user:

```bash
GET users::{uuid}
```

Check TTL:

```bash
TTL users::{uuid}
```

Clear cache (local dev only):

```bash
FLUSHALL
```

---

## 🔐 Redis Cache Configuration

* TTL: **10 minutes**
* Serializer: **JSON (Jackson)**
* Cache Keys: `users::{uuid}`

---

## ⚠️ Important Notes

* **Do NOT use JDK 25** (causes compiler errors)
* Use **JDK 17 or 21 only**
* HikariCP is **auto-configured** (no manual dependency needed)
* Avoid `KEYS *` in production (use `SCAN` instead)

---

## 🧪 Common Errors & Fixes

### ❌ `src refspec main does not match any`

✔ Ensure at least one commit exists

```bash
git add .
git commit -m "Initial commit"
git branch -M main
git push -u origin main
```

---

### ❌ RedisTemplate not found

✔ Ensure dependency exists:

```xml
spring-boot-starter-data-redis
```

✔ Redis must be running on port `6379`

---

## 🎯 Learning Outcomes

* Redis Cache-Aside pattern
* Spring Cache annotations
* MySQL + JPA integration
* RedisTemplate configuration
* HikariCP connection pooling
* Production-ready setup

---

## 📌 Future Enhancements

* Redis Hashes instead of JSON
* Distributed Locks
* JWT + Redis
* Docker Compose (MySQL + Redis + App)
* Monitoring with Actuator

---

## 👤 Author

**Akhil Viswanadhuni**

---

⭐ If this project helped you, give it a star on GitHub!
