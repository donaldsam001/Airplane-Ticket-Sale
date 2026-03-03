# Flight Ticket Booking System - Entity Design Documentation

## Overview

This document describes the complete Java Spring Boot entity model for the flight ticket booking system. The design follows best practices for relational databases, clean architecture, and supports the full lifecycle of flight bookings from search to payment.

---

## Core Entities

### 1. **User** (Customer/Admin)

**Purpose**: Represents registered customers and administrators in the system.

```java
@Entity
@Table(name = "users")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    
    @Column(nullable = false, unique = true)
    String email;              // Login credential
    
    String username;           // Display name
    String passwordHash;       // Hashed password (bcrypt recommended)
    String firstName;          // Customer profile info
    String lastName;
    String phone;              // Contact information
    
    @ManyToMany
    Set<Role> roles;           // ADMIN, CUSTOMER, etc.
    
    LocalDateTime registeredAt;
    Boolean isActive;          // Soft delete support
    
    @OneToMany(mappedBy = "bookedBy")
    List<Booking> bookings;    // Bookings made by this user
}
```

**Key Features**:
- Email-based authentication with password hashing
- Role-based access control via Role entity
- Tracks registration timestamp and active status
- One-to-many relationship with Bookings (one user can make multiple bookings)

**Relationships**:
- OneToMany → Booking (bookedBy)
- ManyToMany → Role

---

### 2. **Flight**

**Purpose**: Represents a scheduled flight with routing, aircraft, and pricing information.

```java
@Entity
@Table(
    name = "flights",
    indexes = {
        @Index(columnList = "flightNumber"),
        @Index(columnList = "departureTime"),
        @Index(columnList = "departure_airport_id, destination_airport_id")
    }
)
public class Flight {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    
    @Column(nullable = false, unique = true)
    String flightNumber;       // e.g., "TG102" (unique identifier)
    
    @ManyToOne(optional = false)
    Airport departureAirport;  // Departure city/airport
    
    @ManyToOne(optional = false)
    Airport destinationAirport; // Arrival city/airport
    
    LocalDateTime departureTime;
    LocalDateTime arrivalTime;
    
    @ManyToOne
    Airline airline;           // Operating airline
    
    @ManyToOne
    Aircraft aircraft;         // Aircraft assigned
    
    Integer totalSeats;        // Capacity
    Integer availableSeats;    // Real-time availability
    
    @Column(columnDefinition = "TEXT")
    String fareRules;          // JSON: Economy/Business/First class prices
    
    @Enumerated(EnumType.STRING)
    FlightStatus flightStatus; // SCHEDULED, DELAYED, CANCELLED, COMPLETED
    
    @OneToMany(mappedBy = "flight", cascade = CascadeType.ALL)
    List<Booking> bookings;    // All bookings for this flight
}
```

**Key Features**:
- Unique flight number for business identification
- Tracks departure/arrival times and airports
- Real-time seat availability management
- Supports multiple fare classes via JSON fareRules
- Flight status tracking (scheduled, delayed, cancelled, etc.)
- Database indexes for common search patterns

**Relationships**:
- ManyToOne → Airport (departure)
- ManyToOne → Airport (destination)
- ManyToOne → Airline
- ManyToOne → Aircraft
- OneToMany → Booking (bookings)

---

### 3. **Booking**

**Purpose**: Represents a complete booking/reservation for one or more passengers on a single flight.

```java
@Entity
@Table(
    name = "bookings",
    indexes = {
        @Index(columnList = "bookingCode"),
        @Index(columnList = "createdAt")
    }
)
public class Booking {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    
    @Column(length = 64, nullable = false, unique = true)
    String bookingCode;        // PNR/Confirmation code (e.g., "ABC123")
    
    @ManyToOne(optional = false)
    Flight flight;             // Flight being booked
    
    @ManyToOne
    User bookedBy;             // Customer who made booking
    
    LocalDateTime createdAt;   // Booking timestamp
    
    @Enumerated(EnumType.STRING)
    BookingStatus status;      // PENDING, CONFIRMED, CANCELLED
    
    @Enumerated(EnumType.STRING)
    PaymentStatus paymentStatus; // UNPAID, PAID, REFUNDED
    
    @Column(precision = 12, scale = 2)
    BigDecimal totalPrice;     // Total cost for all passengers
    
    @Enumerated(EnumType.STRING)
    SeatType seatType;         // ECONOMY, BUSINESS, FIRST
    
    @OneToMany(mappedBy = "booking", cascade = CascadeType.ALL)
    List<Passenger> passengers; // Travelers in this booking
    
    @OneToMany(mappedBy = "booking", cascade = CascadeType.ALL)
    List<Ticket> tickets;      // Issued tickets (one per passenger)
    
    @OneToMany(mappedBy = "booking", cascade = CascadeType.ALL)
    List<Payment> payments;    // All payment records
    
    String notes;              // Special requests, comments
}
```

**Key Features**:
- Unique PNR (booking code) for customer reference
- Aggregates all passengers, tickets, and payments for a single flight reservation
- Tracks overall booking status and payment status
- CascadeType.ALL ensures related entities are managed together
- One-to-many relationships allow single booking for multiple passengers

**Relationships**:
- ManyToOne → Flight
- ManyToOne → User (bookedBy)
- OneToMany → Passenger (passengers)
- OneToMany → Ticket (tickets)
- OneToMany → Payment (payments)

---

### 4. **Passenger**

**Purpose**: Represents an individual traveler within a booking.

```java
@Entity
@Table(name = "passengers")
public class Passenger {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    
    String firstName;
    String lastName;
    
    @Enumerated(EnumType.STRING)
    PassengerType passengerType; // ADULT, CHILD, INFANT
    
    LocalDate dateOfBirth;
    
    @Column(nullable = false, unique = true)
    String passportNumber;     // Travel document
    
    String nationality;
    
    @ManyToOne
    Booking booking;           // Parent booking
    
    @OneToMany(mappedBy = "passenger", cascade = CascadeType.ALL)
    List<Ticket> tickets;      // Issued tickets for this passenger
}
```

**Key Features**:
- Personal identification tied to booking
- Supports different passenger types (adult, child, infant) for pricing rules
- Passport number for travel documentation
- One-to-many with Tickets (passenger can have multiple tickets if multi-leg flight)

**Relationships**:
- ManyToOne → Booking
- OneToMany → Ticket

---

### 5. **Ticket**

**Purpose**: Represents an issued ticket for a specific passenger on a specific flight.

```java
@Entity
@Table(name = "tickets")
public class Ticket {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    
    @Column(nullable = false, unique = true)
    String ticketNumber;       // 13-digit or UUID (airline industry standard)
    
    @ManyToOne(optional = false)
    Booking booking;           // Parent booking
    
    @ManyToOne(optional = false)
    Flight flight;
    
    @ManyToOne(optional = false)
    Passenger passenger;       // Traveler
    
    String seatNumber;         // Assigned seat (e.g., "12A")
    
    @Enumerated(EnumType.STRING)
    SeatType seatType;         // ECONOMY, BUSINESS, FIRST
    
    @Column(precision = 10, scale = 2)
    BigDecimal price;          // Fare paid for this ticket
    
    @Enumerated(EnumType.STRING)
    TicketStatus status;       // ISSUED, CANCELLED, REFUNDED, USED
    
    LocalDateTime issuedAt;    // When ticket was issued
}
```

**Key Features**:
- One ticket per passenger per flight
- Unique ticket number for airline tracking
- Tracks assigned seat and fare price
- Status tracking (issued, cancelled, refunded, used)
- Issuance timestamp for audit trails

**Relationships**:
- ManyToOne → Booking
- ManyToOne → Flight
- ManyToOne → Passenger

---

### 6. **Payment**

**Purpose**: Tracks payment transactions for bookings.

```java
@Entity
@Table(
    name = "payments",
    indexes = {@Index(columnList = "transactionRef")}
)
public class Payment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    
    @Column(nullable = false, unique = true)
    String transactionRef;     // Payment gateway reference
    
    @ManyToOne(optional = false)
    Booking booking;           // Associated booking
    
    @Column(precision = 12, scale = 2)
    BigDecimal amount;         // Amount paid
    
    @Enumerated(EnumType.STRING)
    PaymentMethod paymentMethod; // CREDIT_CARD, PAYPAL, BANK_TRANSFER, WALLET
    
    @Enumerated(EnumType.STRING)
    PaymentStatus status;      // PENDING, COMPLETED, FAILED, REFUNDED
    
    LocalDateTime paidAt;      // Payment timestamp
    
    String gatewayResponse;    // Raw response from payment gateway
}
```

**Key Features**:
- Tracks all payment transactions per booking
- Supports multiple payment methods
- Status tracking for payment lifecycle (pending, completed, failed, refunded)
- Gateway response logging for debugging
- Transaction reference for reconciliation

**Relationships**:
- ManyToOne → Booking

---

### 7. **Airport**

**Purpose**: Represents airports/cities where flights depart/arrive.

```java
@Entity
@Table(name = "airports")
public class Airport {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    
    @Column(length = 10, nullable = false, unique = true)
    String code;               // IATA code (e.g., "BKK", "JFK")
    
    @Column(nullable = false)
    String name;               // Full airport name
    
    String city;               // City
    String country;            // Country
    
    Double latitude;           // Geolocation
    Double longitude;
}
```

**Key Features**:
- IATA code as unique identifier (matches airline industry standard)
- Airport name, city, country for display
- Geolocation for map features
- Referenced by Flight for departure/destination

**No relationships** (read-only reference)

---

### 8. **Airline**

**Purpose**: Represents airline operators managing flights and aircraft.

```java
@Entity
@Table(name = "airlines")
public class Airline {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    
    @Column(nullable = false)
    String name;               // e.g., "Thai Airways"
    
    @Column(length = 10, unique = true)
    String code;               // IATA code (e.g., "TG")
    
    String contactEmail;
    String contactPhone;
    
    @OneToMany(mappedBy = "airline")
    List<Aircraft> aircraft;   // Fleet
    
    @OneToMany(mappedBy = "airline")
    List<Flight> flights;      // Scheduled flights
}
```

**Key Features**:
- IATA airline code for standard identification
- Contact information for support
- One-to-many with Aircraft (fleet management)
- One-to-many with Flight (schedule management)

**Relationships**:
- OneToMany → Aircraft
- OneToMany → Flight

---

### 9. **Aircraft**

**Purpose**: Represents physical aircraft/planes in an airline's fleet.

```java
@Entity
@Table(name = "aircrafts")
public class Aircraft {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    
    @Column(nullable = false)
    String model;              // e.g., "Boeing 737-800"
    
    @Column(nullable = false, unique = true)
    String registrationNumber; // Tail number (unique worldwide)
    
    Integer totalSeats;        // Capacity
    
    @Column(columnDefinition = "TEXT")
    String seatConfiguration;  // JSON: seat layout details
    
    @ManyToOne
    Airline airline;           // Operating airline
    
    @OneToMany(mappedBy = "aircraft")
    List<Flight> flights;      // Flights scheduled
}
```

**Key Features**:
- Unique registration number (tail number) for tracking
- Seat capacity and configuration
- References to operating airline
- Tracked in multiple flights

**Relationships**:
- ManyToOne → Airline
- OneToMany → Flight

---

## Supporting Entities

### **Role** & **Permission**
- RBAC (Role-Based Access Control)
- Roles: ADMIN, CUSTOMER
- Permissions: manage flights, view bookings, process payments, etc.

### **InValidatedToken**
- Tracks revoked JWT tokens for logout functionality
- Stores token JTI (JWT ID) and expiration

---

## Enums

### **BookingStatus**
- `PENDING` - Booking created, awaiting confirmation
- `CONFIRMED` - All validations passed, ready for payment
- `CANCELLED` - Booking cancelled by customer or admin

### **PaymentStatus**
- `UNPAID` - Booking created, payment not received
- `PAID` - Payment successfully processed
- `REFUNDED` - Payment refunded to customer

### **TicketStatus**
- `ISSUED` - Ticket generated and sent to passenger
- `CANCELLED` - Ticket cancelled
- `REFUNDED` - Ticket refunded
- `USED` - Passenger checked in

### **FlightStatus**
- `SCHEDULED` - Flight operating normally
- `DELAYED` - Flight delayed
- `CANCELLED` - Flight cancelled
- `COMPLETED` - Flight departed and arrived

### **PassengerType**
- `ADULT` - Standard fare
- `CHILD` - Child discount (2-12 years)
- `INFANT` - Lap infant (0-2 years)

### **PaymentMethod**
- `CREDIT_CARD`
- `PAYPAL`
- `BANK_TRANSFER`
- `WALLET`

### **SeatType**
- `ECONOMY`
- `BUSINESS`
- `FIRST`

---

## Business Logic Flow: Complete Booking Process

### **1. Flight Search Phase**
```
Customer Search Request (departure, destination, date, passenger count)
  ↓
FlightService.searchFlights() queries Flight repository
  ├─ Filter by airports and date range
  ├─ Check availableSeats > 0
  ├─ Apply pricing rules based on seatType and passengerType
  └─ Return FlightResponse DTOs
  
Result: List of available flights with prices
```

### **2. Booking Creation Phase**
```
Customer initiates booking (flight ID, passengers, seatType)
  ↓
BookingService.createBooking()
  ├─ Generate unique bookingCode (PNR)
  ├─ Validate flight availability
  ├─ Create Booking entity with status=PENDING
  ├─ For each passenger:
  │   └─ Create Passenger entity
  ├─ Set total price based on:
  │   ├─ Flight base fare
  │   ├─ Passenger type discounts (child/infant)
  │   └─ Seat class surcharge (business/first)
  ├─ Create initial Payment entity with status=PENDING
  └─ Reduce Flight.availableSeats by passenger count
  
Database Change: Flight availableSeats decreased (optimistic locking for concurrency)
Result: Booking created with PENDING status, awaiting payment
```

### **3. Payment Processing Phase**
```
Customer proceeds to checkout (bookingCode, payment details)
  ↓
PaymentService.processPayment()
  ├─ Create Payment record (status=PENDING)
  ├─ Call PaymentGateway (Stripe, PayPal, etc.)
  ├─ If payment succeeds:
  │   ├─ Update Payment.status = COMPLETED
  │   ├─ Update Payment.paidAt = now
  │   ├─ Update Booking.paymentStatus = PAID
  │   ├─ Update Booking.status = CONFIRMED
  │   └─ Proceed to ticket issuance
  └─ If payment fails:
      ├─ Update Payment.status = FAILED
      ├─ Update Booking.status = CANCELLED
      ├─ Restore Flight.availableSeats (release reservation)
      └─ Notify customer
      
Database Changes: Payment, Booking, Flight records updated
```

### **4. Ticket Issuance Phase**
```
Payment confirmed, generate tickets for passengers
  ↓
TicketService.issueTickets()
  ├─ For each Passenger in Booking:
  │   ├─ Generate unique ticketNumber (13-digit or UUID)
  │   ├─ Assign seatNumber from seat availability map
  │   ├─ Calculate price per passenger:
  │   │   ├─ Base fare from fareRules
  │   │   ├─ Apply passenger type discount
  │   │   └─ Apply seat class surcharge
  │   ├─ Create Ticket entity (status=ISSUED)
  │   └─ Update seat availability in system
  └─ Update Booking.tickets list
  
Database Change: Ticket entities created for each passenger
Result: Tickets issued, ready for download
```

### **5. Confirmation & Notification Phase**
```
After successful booking
  ↓
NotificationService
  ├─ Send confirmation email with:
  │   ├─ Booking code (PNR)
  │   ├─ Flight details
  │   └─ Ticket numbers and seat assignments
  ├─ Send SMS to customer phone
  └─ Log booking in audit trail

Result: Customer receives confirmation
```

### **6. Cancellation Phase (Optional)**
```
Customer requests cancellation before flight departure
  ↓
BookingService.cancelBooking()
  ├─ Check if cancellation allowed:
  │   └─ Flight departure > current time (refund policy)
  ├─ Update Booking.status = CANCELLED
  ├─ For each Ticket:
  │   └─ Update Ticket.status = CANCELLED
  ├─ Create new Payment record:
  │   ├─ amount = negative (refund amount per policy)
  │   ├─ status = REFUNDED
  │   └─ Process refund through payment gateway
  ├─ Release seats: Flight.availableSeats += passenger count
  └─ Notify customer of refund
  
Database Changes: Booking, Ticket, Payment records updated
Result: Refund processed, customer notified
```

---

## Entity Relationships Diagram

```
User (1) ──────── (N) Booking
   │
   └─ (M) ────────── (M) Role

Flight (1) ──────── (N) Booking ──────── (N) Passenger ──────── (N) Ticket
   │                                                                │
   │                                                                └── (1) Flight
   │
   ├─ (1) ──────── Airport (departure)
   ├─ (1) ──────── Airport (destination)
   ├─ (1) ──────── Airline
   └─ (1) ──────── Aircraft

Airline (1) ──────── (N) Aircraft
         └──────── (N) Flight

Booking (1) ──────── (N) Payment
        └──────── (N) Ticket
```

---

## Repository Layer Interfaces

```java
public interface FlightRepository extends JpaRepository<Flight, Long> {
    List<Flight> findByDepartureAirportAndDestinationAirportAndDepartureTimeAfter(
        Airport departure, Airport destination, LocalDateTime minTime);
    
    Optional<Flight> findByFlightNumber(String flightNumber);
    
    @Query("SELECT f FROM Flight f WHERE f.availableSeats > 0")
    List<Flight> findAvailableFlights();
}

public interface BookingRepository extends JpaRepository<Booking, Long> {
    Optional<Booking> findByBookingCode(String bookingCode);
    List<Booking> findByBookedByAndCreatedAtAfter(User user, LocalDateTime date);
    List<Booking> findByStatus(BookingStatus status);
}

public interface PassengerRepository extends JpaRepository<Passenger, Long> {
    List<Passenger> findByBookingId(Long bookingId);
}

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    Optional<Ticket> findByTicketNumber(String ticketNumber);
    List<Ticket> findByPassengerId(Long passengerId);
}

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    Optional<Payment> findByTransactionRef(String transactionRef);
    List<Payment> findByBookingIdOrderByPaidAtDesc(Long bookingId);
}

public interface AirlineRepository extends JpaRepository<Airline, Long> {
    Optional<Airline> findByCode(String code);
}

public interface AirportRepository extends JpaRepository<Airport, Long> {
    Optional<Airport> findByCode(String code);
}

public interface AircraftRepository extends JpaRepository<Aircraft, Long> {
    List<Aircraft> findByAirlineId(Long airlineId);
    Optional<Aircraft> findByRegistrationNumber(String registrationNumber);
}

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}
```

---

## Service Layer Interfaces

```java
public interface FlightService {
    List<FlightResponse> searchFlights(SearchFlightRequest request);
    FlightResponse getFlightDetails(Long flightId);
    BigDecimal calculateFare(Flight flight, PassengerType type, SeatType seatType);
    void updateAvailableSeats(Flight flight, int count);
}

public interface BookingService {
    BookingResponse createBooking(CreateBookingRequest request, User user);
    BookingResponse getBooking(String bookingCode);
    BookingResponse cancelBooking(String bookingCode);
    List<BookingResponse> getUserBookings(Long userId);
}

public interface TicketService {
    void issueTickets(Booking booking);
    TicketResponse getTicket(String ticketNumber);
    void cancelTicket(String ticketNumber);
}

public interface PaymentService {
    PaymentResponse processPayment(PaymentRequest request, Booking booking);
    PaymentResponse getPayment(Long paymentId);
    void refundPayment(Long paymentId);
}

public interface PassengerService {
    PassengerResponse addPassenger(Booking booking, PassengerRequest request);
    void updatePassenger(Long passengerId, UpdatePassengerRequest request);
    void removePassenger(Long passengerId);
}
```

---

## Data Integrity & Constraints

1. **Unique Constraints**:
   - Flight.flightNumber
   - Booking.bookingCode
   - Ticket.ticketNumber
   - Payment.transactionRef
   - Airport.code
   - Airline.code
   - Aircraft.registrationNumber
   - Passenger.passportNumber
   - User.email

2. **Foreign Key Constraints**:
   - Booking → Flight (mandatory)
   - Ticket → Booking, Flight, Passenger (mandatory)
   - Payment → Booking (mandatory)
   - Flight → Airport (departure/destination, mandatory)

3. **Cascade Operations**:
   - Booking cascade: Delete Booking → Delete Passengers, Tickets, Payments
   - This prevents orphaned records

4. **Optimistic Locking** (Recommended):
   - Add @Version field to Flight for seat availability updates
   - Prevents race conditions when multiple bookings occur simultaneously

5. **Indexing Strategy**:
   - Flight: flightNumber, departureTime, (departure_airport_id, destination_airport_id)
   - Booking: bookingCode, createdAt
   - Payment: transactionRef
   - Improves search and lookup performance

---

## Summary

This entity design provides:
- ✅ Complete flight booking lifecycle management
- ✅ Multi-passenger support with individual ticketing
- ✅ Flexible pricing rules (multiple seat classes, passenger types)
- ✅ Payment tracking with multiple methods
- ✅ Audit trail with timestamps
- ✅ Role-based access control
- ✅ Robust data integrity with constraints and cascades
- ✅ Performance optimization with proper indexing
- ✅ Extensibility for future features (loyalty programs, seat selection, dynamic pricing)
