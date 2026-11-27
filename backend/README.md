# ParkEase Backend (Java + Spring Boot + MySQL)

This is a starter REST API designed for the supplied ParkEase HTML/CSS frontend.

## Requirements
- JDK 17 or newer
- Maven 3.9+
- MySQL Server 8+

## 1. Create the database
Run in MySQL Workbench:
```sql
CREATE DATABASE parkease;
```

## 2. Configure the database
Configure your MySQL username/password with environment variables, or edit `src/main/resources/application.properties`:
- `DB_USERNAME` (default `root`)
- `DB_PASSWORD` (default blank)
- `DB_URL` (default local MySQL database URL)

For deployment, set a long random `JWT_SECRET` and configure `FRONTEND_ORIGIN`.

## 3. Run
From this folder:
```bash
mvn spring-boot:run
```
API runs at `http://localhost:8080`.
Check `http://localhost:8080/api/health`.

## Demo admin
- Email: `admin@parkease.com`
- Password: `Admin@123`

Change this password before using the project outside a local demo.

## API endpoints

### Public
- `POST /api/auth/register` JSON: `{"name":"Aastha","email":"aastha@example.com","phone":"9876543210","password":"password123"}`
- `POST /api/auth/login` JSON: `{"email":"aastha@example.com","password":"password123"}`
- `GET /api/locations`
- `GET /api/locations/{locationId}/slots?startTime=2026-11-14T17:00:00&endTime=2026-11-14T19:00:00`
- `GET /api/health`

Register/login returns `{token,userId,name,email,role}`. Send the token on protected requests:
`Authorization: Bearer YOUR_TOKEN`

### Authenticated user
- `POST /api/bookings` JSON: `{"slotId":1,"startTime":"2026-11-14T17:00:00","endTime":"2026-11-14T19:00:00"}`
- `GET /api/bookings/mine`
- `PUT /api/bookings/{bookingId}/cancel`

### Admin only
- `GET /api/admin/bookings/pending`
- `PUT /api/admin/bookings/{bookingId}/approve`
- `PUT /api/admin/bookings/{bookingId}/reject`
- `GET /api/admin/stats`

## Notes
- Passwords are stored as BCrypt hashes.
- JWT tokens expire after 24 hours.
- Booking creation checks for overlapping pending/approved reservations and calculates price by rounded-up hours.
- This is a college-project starter, not a production payment or parking-gate system. A payment gateway, stronger concurrent-booking protection, audit logging, HTTPS, rate limiting, and production secret management still need to be added.
- The current frontend pages contain hard-coded demo content and inline demo redirects/alerts. They must be updated to call these API endpoints before the whole app works end-to-end.
