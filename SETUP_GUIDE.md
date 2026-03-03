# SkyBook Project Setup Guide

This guide covers the complete setup for both the Spring Boot backend and Next.js frontend of the SkyBook flight booking system.

## Table of Contents
1. [System Requirements](#system-requirements)
2. [Database Setup](#database-setup)
3. [Backend Setup](#backend-setup)
4. [Frontend Setup](#frontend-setup)
5. [Running the Application](#running-the-application)
6. [Integration Testing](#integration-testing)

## System Requirements

### For Backend
- **Java**: JDK 17 or higher
- **Maven**: 3.8.0 or higher
- **PostgreSQL**: 14 or higher
- **Git**: For version control

### For Frontend
- **Node.js**: 18.0.0 or higher
- **npm**: 9.0.0 or higher (comes with Node.js)
- **Git**: For version control

## Database Setup

### PostgreSQL Installation

#### On macOS (using Homebrew)
```bash
brew install postgresql
brew services start postgresql
```

#### On Ubuntu/Debian
```bash
sudo apt-get install postgresql postgresql-contrib
sudo systemctl start postgresql
```

#### On Windows
Download and install from [postgresql.org](https://www.postgresql.org/download/windows/)

### Creating the Database

1. **Connect to PostgreSQL**
```bash
psql -U postgres
```

2. **Create the database**
```sql
CREATE DATABASE airplane_ticket_sale;
CREATE USER skybook WITH ENCRYPTED PASSWORD 'skybook_password';
GRANT ALL PRIVILEGES ON DATABASE airplane_ticket_sale TO skybook;
```

3. **Exit PostgreSQL**
```sql
\q
```

## Backend Setup

### 1. Clone and Navigate
```bash
cd /vercel/share/v0-project
```

### 2. Configure application.yaml

Edit `src/main/resources/application.yaml`:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/airplane_ticket_sale
    username: skybook
    password: skybook_password
    driver-class-name: org.postgresql.Driver
  
  jpa:
    hibernate:
      ddl-auto: update
    properties:
      hibernate:
        dialect: org.hibernate.dialect.PostgreSQL10Dialect
        format_sql: true
  
  server:
    port: 8080

jwt:
  secret: your_jwt_secret_key_change_this_in_production
  expiration: 86400000

application:
  version: 1.0.0
```

### 3. Build the Backend
```bash
mvn clean install
```

### 4. Run the Backend
```bash
mvn spring-boot:run
```

The backend will start on `http://localhost:8080`

### 5. Verify Backend

Check that the API is running:
```bash
curl http://localhost:8080/api/flights
```

## Frontend Setup

### 1. Install Dependencies
```bash
npm install
```

### 2. Configure Environment Variables

Create `.env.local`:
```env
NEXT_PUBLIC_API_URL=http://localhost:8080/api
```

### 3. Run Development Server
```bash
npm run dev
```

The frontend will start on `http://localhost:3000`

### 4. Build for Production
```bash
npm run build
npm start
```

## Running the Application

### Development Environment

**Terminal 1 - Backend:**
```bash
cd /vercel/share/v0-project
mvn spring-boot:run
```

**Terminal 2 - Frontend:**
```bash
cd /vercel/share/v0-project
npm run dev
```

**Access the Application:**
- Frontend: http://localhost:3000
- Backend API: http://localhost:8080/api
- API Documentation: http://localhost:8080/swagger-ui.html

### Production Environment

**Backend:**
```bash
mvn clean package
java -jar target/airplane-ticket-sale-1.0.0.jar
```

**Frontend:**
```bash
npm run build
npm start
```

## Integration Testing

### 1. Test User Registration
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john@example.com",
    "password": "password123",
    "phone": "+1234567890"
  }'
```

### 2. Test User Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john@example.com",
    "password": "password123"
  }'
```

### 3. Test Flight Search
```bash
curl -X GET "http://localhost:8080/api/flights/search?departureAirportId=1&arrivalAirportId=2&departureDate=2024-03-15" \
  -H "Authorization: Bearer YOUR_TOKEN"
```

### 4. Frontend Integration
1. Navigate to http://localhost:3000
2. Register a new account
3. Search for flights
4. Complete a booking
5. Verify in admin dashboard

## Troubleshooting

### Backend Issues

**PostgreSQL Connection Failed**
- Check PostgreSQL is running: `psql -U postgres`
- Verify connection string in `application.yaml`
- Check username/password

**Compilation Errors**
```bash
mvn clean compile
```

**Port Already in Use**
```bash
# Change port in application.yaml
# Or kill process using port 8080
lsof -i :8080
kill -9 <PID>
```

### Frontend Issues

**API Connection Failed**
- Check backend is running on port 8080
- Verify `NEXT_PUBLIC_API_URL` in `.env.local`
- Check browser console for CORS errors

**Module Not Found**
```bash
rm -rf node_modules package-lock.json
npm install
```

**Port Already in Use**
```bash
# Default development port is 3000
# Change with: npm run dev -- -p 3001
```

## Database Seeding

### Create Sample Data

Connect to the database and run:
```sql
-- Insert Airlines
INSERT INTO airlines (id, code, name) VALUES
(1, 'AA', 'American Airlines'),
(2, 'DL', 'Delta Airlines'),
(3, 'UA', 'United Airlines');

-- Insert Airports
INSERT INTO airports (id, code, name, city, country) VALUES
(1, 'JFK', 'John F. Kennedy', 'New York', 'USA'),
(2, 'LAX', 'Los Angeles International', 'Los Angeles', 'USA'),
(3, 'ORD', 'Chicago O''Hare', 'Chicago', 'USA');

-- Insert Aircraft
INSERT INTO aircraft (id, model, manufacturer, total_seats) VALUES
(1, 'Boeing 737', 'Boeing', 180),
(2, 'Airbus A380', 'Airbus', 450);
```

## Deployment

### Docker Deployment

Create `Dockerfile` for backend:
```dockerfile
FROM openjdk:17
COPY target/airplane-ticket-sale-1.0.0.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
```

Create `Dockerfile` for frontend:
```dockerfile
FROM node:18-alpine
WORKDIR /app
COPY package*.json ./
RUN npm install
COPY . .
RUN npm run build
EXPOSE 3000
CMD ["npm", "start"]
```

### Using Docker Compose

Create `docker-compose.yml`:
```yaml
version: '3'
services:
  postgres:
    image: postgres:15
    environment:
      POSTGRES_DB: airplane_ticket_sale
      POSTGRES_USER: skybook
      POSTGRES_PASSWORD: skybook_password
    ports:
      - "5432:5432"

  backend:
    build: .
    ports:
      - "8080:8080"
    depends_on:
      - postgres
    environment:
      SPRING_DATASOURCE_URL: jdbc:postgresql://postgres:5432/airplane_ticket_sale

  frontend:
    build: ./frontend
    ports:
      - "3000:3000"
    depends_on:
      - backend
```

Run with:
```bash
docker-compose up
```

## Next Steps

1. Read [ENTITY_DESIGN_DOCUMENTATION.md](./ENTITY_DESIGN_DOCUMENTATION.md) for system architecture
2. Read [FRONTEND_README.md](./FRONTEND_README.md) for frontend details
3. Explore the API endpoints in the backend
4. Configure authentication and security settings
5. Set up email notifications
6. Implement payment gateway integration

## Support

For issues or questions:
1. Check the troubleshooting section above
2. Review API logs in the backend console
3. Check browser console for frontend errors
4. Review database logs in PostgreSQL

## License

Proprietary - All rights reserved
