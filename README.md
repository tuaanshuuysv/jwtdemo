# JWT Demo (Spring Boot 3 + Security 6 + JJWT)

## Fixed note
- `JwtService#getSignInKey()` now returns `javax.crypto.SecretKey` (required by JJWT 0.12 `verifyWith`).

## Features
- Register (`/api/auth/register`) -> create user in H2
- Login (`/api/auth/login`) -> returns JWT
- Public endpoint: `/api/hello/public`
- Secured endpoint: `/api/hello/secure` (requires `Authorization: Bearer <token>`)
- Stateless security with a custom JWT filter
- H2 in-memory DB

## Run
```bash
mvn spring-boot:run
```
