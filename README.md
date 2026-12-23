# URL Shortener

A Spring Boot API for creating short links, redirecting to original URLs, and managing links by user. Uses PostgreSQL and JWT authentication.

## Requirements

- Java 25
- PostgreSQL

## Run locally

Create a PostgreSQL database, then provide these environment variables to the app:

```text
Db_Uri=jdbc:postgresql://localhost:5432/url_shortener
Db_Username=your_database_user
Db_Password=your_database_password
JWT_SECRET_BASE64=your_base64_encoded_secret
```

The decoded JWT secret should be at least 32 bytes.

Run on Windows:

```powershell
./mvnw.cmd spring-boot:run
```

The API runs at `http://localhost:8080`.

## API

Register and log in:

```http
POST /api/auth/register
Content-Type: application/json

{"userName":"alice","email":"alice@example.com","password":"a-strong-password"}
```

```http
POST /api/auth/login
Content-Type: application/json

{"userName":"alice","password":"a-strong-password"}
```

Use the returned token for protected endpoints:

```http
Authorization: Bearer <accessToken>
```

| Method | Path | Access | Description |
|---|---|---|---|
| `POST` | `/api/auth/register` | Public | Register an account |
| `POST` | `/api/auth/login` | Public | Get an access token |
| `POST` | `/api/url` | Token | Create a short link |
| `GET` | `/api/url` | Token | Find link details by original URL (JSON body with `originalURL`) |
| `GET` | `/api/urls/my-urls` | Token | List the current user's active, unexpired links |
| `DELETE` | `/api/url/{id}` | Token | Delete one of the current user's links |
| `GET` | `/{shortcode}` | Public | Redirect to the original URL |

Create a short link with an optional ISO-8601 expiry time:

```http
POST /api/url
Authorization: Bearer <accessToken>
Content-Type: application/json

{"originalURL":"https://example.com","expiresAt":"2027-01-01T00:00:00Z"}
```

If `expiresAt` is omitted, the link expires after 10 days.
