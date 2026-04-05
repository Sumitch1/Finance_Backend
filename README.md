Finance Management Backend

This is a backend project built using Spring Boot and MongoDB to manage financial records, users, and dashboard analytics.

Project Overview This project includes:
User management with roles (Admin, Analyst, Viewer) Financial transaction management Dashboard APIs for summary and trends JWT-based authentication Role-based access control 2. Technologies Used Java 17 Spring Boot Spring Security Spring Data MongoDB MongoDB Maven Lombok 3. Project Setup (Step by Step)

Step 1: Install required tools

Install Java 17 Install Maven Install and run MongoDB locally

Step 2: Clone the project git clone https://github.com/Sumitch1/Finance-Backend.git

cd finance-backend

Step 3: Configure database Open application.properties and set: spring.data.mongodb.uri=mongodb://localhost:27017/finance_db

Step 4: Build the project mvn clean install

Step 5: Run the application mvn spring-boot:run

Build and Run JAR
To create JAR file: mvn clean package

To run JAR file: java -jar target/finance-backend-0.0.1-SNAPSHOT.jar

Authentication Flow
Step 1: Register user POST /auth/register

Step 2: Login POST /auth/login

Step 3: Copy JWT token from response

Step 4: Add token in header Authorization: Bearer

Default Test Users
++++Admin username: admin password: admin123

++++Analyst username: analyst password: analyst123

++++Viewer username: viewer password: viewer123

API Endpoints
===Auth APIs

POST /auth/register POST /auth/login

===User APIs (Admin only)

POST /users GET /users PUT /users/{id} DELETE /users/{id}

===Transaction APIs

POST /transactions GET /transactions PUT /transactions/{id} DELETE /transactions/{id}

====Dashboard APIs GET /dashboard/summary

Role-Based Access
------Viewer

Can only view dashboard

------Analyst

Can view transactions and dashboard

-----Admin

Full access (users + transactions + dashboard)

|| Features ||

CRUD operations for transactions Filtering and pagination Dashboard summary and trends Role-based security JWT authentication Soft delete support

||Testing ||

Used JUnit for testing Tested transaction service

|| Assumptions ||

Roles are predefined MongoDB is running locally JWT secret is configured

|| Limitations||

JWT is basic (no refresh token) No frontend included Limited testing Dashboard uses simple Java logic

|| Future Improvements ||

Add Swagger documentation Add unit and integration tests Improve performance using caching Add frontend UI

|| Challenges Faced ||

Understanding JWT authentication and role-based access control Understanding how Spring Security filters work Understanding stateless authentication.

Thank you
