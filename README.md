# URL Shortener

A RESTful URL Shortening service built using **Java, Spring Boot, Spring Data JPA, and PostgreSQL**. It allows users to convert long URLs into compact, shareable links and redirect visitors to their original destinations.

## Features

- **URL Shortening:** Generate unique short codes for long URLs.
- **URL Redirection:** Redirect users from a shortened URL to the original destination.
- **Persistent Storage:** Store URL mappings in PostgreSQL using Spring Data JPA.
- **RESTful API:** Structured endpoints for managing URL resources.
- **User Authentication:** JWT-based authentication (in progress).
- **User-specific URLs:** Associate shortened URLs with their respective owners (in progress).

## Tech Stack

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | Application framework |
| Spring Data JPA | Database operations |
| Hibernate | ORM |
| PostgreSQL | Relational database |
| Maven | Dependency management |
| Spring Security | Authentication and authorization |
| JWT | Token-based authentication |

## Project Structure

```text
src/main/java/mini/project/UrlShortner/
│
├── Config/
├── Controller/
├── DTO/
├── Entity/
├── Repository/
├── Service/
└── UrlShortnerApplication.java
```

## Getting Started

### Prerequisites

Make sure you have the following installed:

- Java 21 or compatible version
- Maven
- PostgreSQL

### 1. Clone the Repository

```bash
git clone <your-repository-url>
cd UrlShortner
```

### 2. Create the Database

Create a PostgreSQL database:

```sql
CREATE DATABASE url_shortener;
```

### 3. Configure Environment Variables

Configure the following environment variables:

```env
DB_URI=jdbc:postgresql://localhost:5432/url_shortener
DB_USERNAME=your_username
DB_PASSWORD=your_password
JWT_SECRET_BASE64=your_base64_encoded_secret
```

Make sure the corresponding placeholders are configured in `application.properties`.

### 4. Run the Application

Using Maven:

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

The application will start on:

```text
http://localhost:8080
```

## API Endpoints

The following describes the intended API functionality. Update the paths and HTTP methods to match your actual controller mappings.

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register a user |
| POST | `/api/auth/login` | Authenticate and receive a JWT |
| POST | `/api/urls` | Create a shortened URL |
| GET | `/api/urls` | Retrieve the authenticated user's URLs |
| GET | `/api/urls/{id}` | Retrieve a URL by ID |
| DELETE | `/api/urls/{id}` | Delete a URL |
| GET | `/{shortCode}` | Redirect to the original URL |

### Authentication

Protected endpoints require a JWT access token in the Authorization header:

```http
Authorization: Bearer <your_access_token>
```

## How It Works

1. A user submits a long URL through the REST API.
2. The application generates a unique short code.
3. The original URL and its short code are stored in PostgreSQL.
4. When someone visits the shortened link, the application looks up the corresponding original URL.
5. The visitor is redirected to the original destination.

## Future Improvements

- URL analytics and click tracking
- Expiration dates for shortened URLs
- Custom short codes
- Rate limiting
- Refresh token support
- Improved error handling and validation
- Deployment to a cloud platform

## Author

**Vansh**

