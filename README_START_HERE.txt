PARKEASE FULL-STACK PROJECT
=========================
frontend/ : existing HTML/CSS, updated JavaScript connected to REST API
backend/  : Java Spring Boot + MySQL REST API

BACKEND:
1. Install JDK 17+, Maven 3.9+, MySQL 8+.
2. MySQL Workbench: CREATE DATABASE parkease;
3. Configure MySQL username/password in backend/src/main/resources/application.properties or with DB_USERNAME and DB_PASSWORD environment variables. The default is root with a blank password.
4. Open CMD in backend folder: mvn spring-boot:run
5. Check http://localhost:8080/api/health

FRONTEND:
1. Open frontend folder in VS Code.
2. Use VS Code Live Server.
3. Open frontend/index.html with Live Server (http://127.0.0.1:5500).
4. Register and log in.

DEMO ADMIN: admin@parkease.com / Admin@123
API base: http://localhost:8080/api (frontend/js/api.js)
This local college-project prototype does not include real payment processing.
Change demo admin password and JWT secret before deployment.
