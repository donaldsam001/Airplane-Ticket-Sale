# Airplane-Ticket-Sale
Author: Donald Sam

src/
├── main/
│   ├── java/
│   │   ├── com/
│   │       ├── example/
│   │           ├── AirPlaneTicketSale/
│   │               ├── Configuration/
│   │               │   ├── ApplicationInitConfig.java
│   │               │   ├── CustomJwtDecoder.java
│   │               │   ├── JWTAuthenticationEntryPoint.java
│   │               │   └── SecurityConfig.java
│   │               ├── Constant/
│   │               │   └── PredefinedRole.java
│   │               ├── Controller/
│   │               │   ├── AdminController.java
│   │               │   ├── AuthenticationController.java
│   │               │   ├── PermissionController.java
│   │               │   ├── RoleController.java
│   │               │   └── UserController.java
│   │               ├── DTO/
│   │               │   ├── Enums/
│   │               │   │   ├── BookingStatus.java
│   │               │   │   ├── FlightStatus.java
│   │               │   │   ├── PassengerType.java
│   │               │   │   ├── PaymentMethod.java
│   │               │   │   ├── PaymentStatus.java
│   │               │   │   ├── SeatType.java
│   │               │   │   └── TicketStatus.java
│   │               │   ├── Request/
│   │               │   │   ├── AuthenticationRequest.java
│   │               │   │   ├── CancelRequest.java
│   │               │   │   ├── CreateAircraftRequest.java
│   │               │   │   ├── CreateAirlineRequest.java
│   │               │   │   ├── CreateAirportRequest.java
│   │               │   │   ├── CreateBookingRequest.java
│   │               │   │   ├── CreateFlightRequest.java
│   │               │   │   ├── CreateTicketRequest.java
│   │               │   │   ├── DisableUserRequest.java
│   │               │   │   ├── IntrospectRequest.java
│   │               │   │   ├── LogoutRequest.java
│   │               │   │   ├── PassengerRequest.java
│   │               │   │   ├── PaymentRequest.java
│   │               │   │   ├── PermissionRequest.java
│   │               │   │   ├── RefreshRequest.java
│   │               │   │   ├── RoleRequest.java
│   │               │   │   ├── SearchFlightRequest.java
│   │               │   │   ├── UpdateAircraftRequest.java
│   │               │   │   ├── UpdateAirlineRequest.java
│   │               │   │   ├── UpdateAirportRequest.java
│   │               │   │   ├── UpdateBookingRequest.java
│   │               │   │   ├── UpdateFlightRequest.java
│   │               │   │   ├── UpdatePassengerRequest.java
│   │               │   │   ├── UserRegistrationRequest.java
│   │               │   │   └── UserUpdateRequest.java
│   │               │   ├── Respone/
│   │               │       ├── APIResponse.java
│   │               │       ├── AircraftResponse.java
│   │               │       ├── AirlineResponse.java
│   │               │       ├── AirportResponse.java
│   │               │       ├── AuthenticationResponse.java
│   │               │       ├── BookingResponse.java
│   │               │       ├── FlightResponse.java
│   │               │       ├── IntrospectResponse.java
│   │               │       ├── PaymentGatewayResponse.java
│   │               │       ├── PermissionResponse.java
│   │               │       ├── RoleResponse.java
│   │               │       ├── TicketResponse.java
│   │               │       └── UserResponse.java
│   │               ├── Entity/
│   │               │   ├── Aircraft.java
│   │               │   ├── Airline.java
│   │               │   ├── Airport.java
│   │               │   ├── Booking.java
│   │               │   ├── Flight.java
│   │               │   ├── InValidatedToken.java
│   │               │   ├── Passenger.java
│   │               │   ├── Payment.java
│   │               │   ├── Permission.java
│   │               │   ├── Role.java
│   │               │   ├── Ticket.java
│   │               │   └── User.java
│   │               ├── Exception/
│   │               │   ├── AppException.java
│   │               │   ├── ErrorCode.java
│   │               │   └── GlobalExceptionHandler.java
│   │               ├── Mapper/
│   │               │   ├── AircraftMapper.java
│   │               │   ├── AirlineMapper.java
│   │               │   ├── AirportMapper.java
│   │               │   ├── BookingMapper.java
│   │               │   ├── FlightMapper.java
│   │               │   ├── PermisstionMapper.java
│   │               │   ├── RoleMapper.java
│   │               │   ├── TicketMapper.java
│   │               │   └── UserMapper.java
│   │               ├── Repository/
│   │               │   ├── AircraftRepository.java
│   │               │   ├── AirlineRepository.java
│   │               │   ├── AirportRepository.java
│   │               │   ├── BookingRepository.java
│   │               │   ├── BookingService.java
│   │               │   ├── FlightRepository.java
│   │               │   ├── FlightService.java
│   │               │   ├── InvalidatedTokenRepository.java
│   │               │   ├── PaymentRepository.java
│   │               │   ├── PaymentService.java
│   │               │   ├── PermissionRepository.java
│   │               │   ├── RoleRepository.java
│   │               │   ├── TicketRepository.java
│   │               │   ├── UserRepository.java
│   │               │   └── UserService.java
│   │               ├── Service/
│   │               │   ├── AdminService.java
│   │               │   ├── AuthenticationService.java
│   │               │   ├── BookingServiceImpl.java
│   │               │   ├── FlightServiceImpl.java
│   │               │   ├── PaymentServiceImpl.java
│   │               │   ├── PermissionService.java
│   │               │   ├── RoleService.java
│   │               │   └── UserServiceImpl.java
│   │               ├── Validator/
│   │               │   ├── PasswordConstraint.java
│   │               │   └── UserpasswordValidator.java
│   │               └── AirPlaneTicketSaleApplication.java
│   ├── resources/
│       ├── application-prod.yaml
│       └── application.yaml
├── test/
├── java/
│   ├── com/
│       ├── example/
│           ├── AirPlaneTicketSale/
│               ├── Controller/
│               │   ├── UserControllerIntegrationTest.java
│               │   └── UserControllerTest.java
│               ├── Service/
│               │   └── UserServiceTest.java
│               └── AirPlaneTicketSaleApplicationTests.java
├── resources/
└── test.properties


Build docker image
docker build -t <account>/my-app:0.0.1 .
docker build -t my-app:0.0.1 .


Push docker image to Docker Hub
docker image push <account>/my-app:0.0.1


Docker run
docker run -d my-app:0.0.1

Create network:
docker network create sam-network

Start MySQL in sam-network
docker run --network sam-network --name mysql-build -p 3306:3306 -e MYSQL_ROOT_PASSWORD=root -d mysql:8.0-debian

Run your application in sam-network
docker run --name my-app --network sam-network -p 8080:8080 -e DBMS_CONNECTION=jdbc:mysql://mysql-build:3306/airplane_ticket_sale my-app:0.0.1


Build Docker local
docker run --name mysql -p 3306:3306 -e MYSQL_ROOT_PASSWORD=root -d mysql:8.0-debian