✈️ Airplane Ticket Sale System
Author: Donald Sam

This project is a Spring Boot-based backend application for managing airplane ticket sales, featuring flight scheduling, user booking, and payment processing with robust role-based access control (RBAC).

💻 Tech Stack
Java 21: Core programming language.

Spring Boot 3.3.5: Main application framework.

Spring Security & JWT: Authentication and authorization.

MySQL: Relational database for production and development.

Docker: Containerization for deployment.

MapStruct & Lombok: Reducing boilerplate code.

Testcontainers: Integration testing with real database containers.

🚀 Key Features
User Management: Registration, profile updates, and account disabling.

Flight Management: Search for flights and manage schedules (Admin only).

Booking System: Support for multiple passengers per booking with seat type selection (Economy, Business, etc.).

Payment Processing: Integrated payment lifecycle including callbacks and refunds.

RBAC: Predefined roles including ADMIN, MANAGER, SALES_AGENT, and CUSTOMER with granular permissions like FLIGHT_EDIT and BOOKING_CREATE.

🛠️ Prerequisites
JDK 21 or higher.

Maven (or use the included ./mvnw wrapper).

Docker installed and running.

📦 Building the Project
To build the project and generate the JAR file locally, run:

Bash
./mvnw clean package -DskipTests
🐳 Running with Docker
1. Create a Docker Network
Ensure the application and database can communicate:

Bash
docker network create sam-network
2. Start MySQL Container
Run a MySQL instance within the created network:

Bash
docker run --network sam-network --name mysql-build \
  -p 3306:3306 \
  -e MYSQL_ROOT_PASSWORD=root \
  -d mysql:8.0-debian
3. Build the Application Image
Use the provided Dockerfile to build the image:

Bash
docker build -t airplane-ticket-sale:0.0.1 .
4. Run the Application
Connect the application to the MySQL container using environment variables:

Bash
docker run --name my-app --network sam-network \
  -p 8080:8080 \
  -e DBMS_CONNECTION=jdbc:mysql://mysql-build:3306/airplane_ticket_sale \
  -e DBMS_USERNAME=root \
  -e DBMS_PASSWORD=root \
  airplane-ticket-sale:0.0.1
🔑 Initial Configuration
Default Admin Account: On the first run, the system creates an admin user:

Email: admin123@example.com

Password: admin

Endpoints: The server runs on port 8080 with the context path /airplane.

🧪 Testing
The project includes unit and integration tests using H2 and Testcontainers.

Bash
./mvnw test
📖 API Documentation (Summary)
Auth: /airplane/auth/token (Login), /airplane/auth/logout.

Users: /airplane/users (Register/Info).

Flights: /airplane/admin/flights/search (Search), /airplane/admin/flight (Create).

Bookings: /airplane/users/{flightNumber}/booking.
