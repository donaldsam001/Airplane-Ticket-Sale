package com.example.AirPlaneTicketSale.Configuration;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import com.example.AirPlaneTicketSale.Constant.PredefinedRole;
import com.example.AirPlaneTicketSale.DTO.Enums.BookingStatus;
import com.example.AirPlaneTicketSale.DTO.Enums.FlightStatus;
import com.example.AirPlaneTicketSale.DTO.Enums.PassengerType;
import com.example.AirPlaneTicketSale.DTO.Enums.PaymentStatus;
import com.example.AirPlaneTicketSale.DTO.Enums.SeatType;
import com.example.AirPlaneTicketSale.Entity.*;
import com.example.AirPlaneTicketSale.Repository.*;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Slf4j
@Configuration
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ApplicationInitConfig {
    PasswordEncoder passwordEncoder;

    @NonFinal
    static final String email = "admin123@example.com";

    @NonFinal
    static final String password = "admin";

    @Bean
    @ConditionalOnProperty(
            prefix = "spring",
            value = "datasource.driverClassName",
            havingValue = "com.mysql.cj.jdbc.Driver")
    ApplicationRunner applicationRunner(UserRepository userRepository, RoleRepository roleRepository) {
        log.info("Initializing application.....");
        return args -> {
            if (userRepository.findByEmail(email).isEmpty()) {
                roleRepository.save(Role.builder()
                        .name(PredefinedRole.CUSTOMER_ROLE)
                        .description("Customer role")
                        .build());

                Role adminRole = roleRepository.save(Role.builder()
                        .name(PredefinedRole.ADMIN_ROLE)
                        .description("Admin role")
                        .build());

                var roles = new HashSet<Role>();
                roles.add(adminRole);

                User user = User.builder()
                        .email(email)
                        .passwordHash(passwordEncoder.encode(password))
                        .roles(roles)
                        .build();

                userRepository.save(user);
                log.warn("admin user has been created with default password: admin, please change it");
            }
            log.info("Application initialization completed .....");
        };
    }

    @Bean
    @ConditionalOnProperty(
            prefix = "spring",
            value = "datasource.driverClassName",
            havingValue = "com.mysql.cj.jdbc.Driver")
    ApplicationRunner initRoleAndPermission(RoleRepository roleRepository, PermissionRepository permissionRepository) {
        log.info("Initial role and permission...");
        return args -> {

            // 1️⃣ Define all permissions
            String[][] permissionsData = {
                {"USER_MANAGE", "Manage users, roles, and access levels"},
                {"FLIGHT_VIEW", "View flight list and schedules"},
                {"FLIGHT_EDIT", "Add or modify flight info"},
                {"BOOKING_CREATE", "Create new bookings"},
                {"BOOKING_EDIT", "Modify or cancel existing bookings"},
                {"TICKET_ISSUE", "Generate ticket and seat assignment"},
                {"PAYMENT_PROCESS", "Handle payment and refunds"},
                {"REPORT_VIEW", "View reports on sales/revenue"},
                {"CONFIG_EDIT", "Modify system configuration"},
                {"LOG_VIEW", "Access system logs or audit data"},
                {"PROMO_MANAGE", "Add or modify promotions or discounts"},
                {"SELF_MANAGE", "Manage own account and bookings"}
            };

            // 2️⃣ Save permissions if not already present
            for (String[] p : permissionsData) {
                permissionRepository
                        .findById(p[0])
                        .orElseGet(() -> permissionRepository.save(new Permission(p[0], p[1])));
            }

            // Reload from DB for association
            Map<String, Permission> allPermissions =
                    permissionRepository.findAll().stream().collect(Collectors.toMap(Permission::getName, p -> p));

            // 3️⃣ Define role-permission mapping
            Map<String, Set<String>> rolePerms = new LinkedHashMap<>();
            rolePerms.put(
                    "ADMIN",
                    Set.of(
                            "USER_MANAGE",
                            "FLIGHT_VIEW",
                            "FLIGHT_EDIT",
                            "BOOKING_CREATE",
                            "BOOKING_EDIT",
                            "TICKET_ISSUE",
                            "PAYMENT_PROCESS",
                            "REPORT_VIEW",
                            "CONFIG_EDIT",
                            "LOG_VIEW",
                            "PROMO_MANAGE",
                            "SELF_MANAGE"));
            rolePerms.put(
                    "MANAGER",
                    Set.of(
                            "FLIGHT_VIEW",
                            "FLIGHT_EDIT",
                            "BOOKING_CREATE",
                            "BOOKING_EDIT",
                            "TICKET_ISSUE",
                            "PAYMENT_PROCESS",
                            "REPORT_VIEW",
                            "PROMO_MANAGE",
                            "SELF_MANAGE"));
            rolePerms.put(
                    "SALES_AGENT",
                    Set.of(
                            "FLIGHT_VIEW",
                            "BOOKING_CREATE",
                            "BOOKING_EDIT",
                            "TICKET_ISSUE",
                            "PAYMENT_PROCESS",
                            "REPORT_VIEW",
                            "SELF_MANAGE"));
            rolePerms.put(
                    "CUSTOMER",
                    Set.of("FLIGHT_VIEW", "BOOKING_CREATE", "BOOKING_EDIT", "PAYMENT_PROCESS", "SELF_MANAGE"));
            rolePerms.put(
                    "SYSTEM",
                    Set.of(
                            "FLIGHT_VIEW",
                            "FLIGHT_EDIT",
                            "BOOKING_CREATE",
                            "BOOKING_EDIT",
                            "TICKET_ISSUE",
                            "PAYMENT_PROCESS",
                            "REPORT_VIEW",
                            "LOG_VIEW"));

            // 4️⃣ Save roles with assigned permissions
            for (Map.Entry<String, Set<String>> entry : rolePerms.entrySet()) {
                String roleName = entry.getKey();
                Set<Permission> perms =
                        entry.getValue().stream().map(allPermissions::get).collect(Collectors.toSet());

                Role role = roleRepository
                        .findById(roleName)
                        .orElse(new Role(roleName, roleName + " role", new HashSet<>()));

                role.setPermissions(perms);
                roleRepository.save(role);
            }

            System.out.println("✅ Roles and permissions initialized successfully.");
        };
    }

    @Bean
    @ConditionalOnProperty(
            prefix = "spring",
            value = "datasource.driverClassName",
            havingValue = "com.mysql.cj.jdbc.Driver")
    ApplicationRunner initDemoData(
            AirlineRepository airlineRepository,
            AirportRepository airportRepository,
            AircraftRepository aircraftRepository,
            FlightRepository flightRepository,
            UserRepository userRepository,
            BookingRepository bookingRepository) {
        return args -> {
            log.info("Initializing 20 Sample Datasets...");

            /*
             * -------------------------------
             * 1️⃣ 20 Airlines
             * -------------------------------
             */
            String[][] airlineData = {
                {"VN01", "Vietnam Airlines", "support@vietnamairlines.com", "+84-24-38320320"},
                {"VJ02", "VietJet Air", "info@vietjetair.com", "+84-1900-1886"},
                {"QH03", "Bamboo Airways", "19001166@bambooairways.com", "+84-1900-1166"},
                {"VU04", "Vietravel Airlines", "customercare@vietravelairlines.vn", "+84-1900-6686"},
                {"SQ05", "Singapore Airlines", "contact@singaporeair.com", "+65-6223-8888"},
                {"TG06", "Thai Airways", "contact@thaiairways.com", "+66-2356-1111"},
                {"MH07", "Malaysia Airlines", "support@malaysiaairlines.com", "+60-1300-88-3000"},
                {"CX08", "Cathay Pacific", "support@cathaypacific.com", "+852-2747-3333"},
                {"JL09", "Japan Airlines", "support@jal.com", "+81-3-6733-3000"},
                {"KE10", "Korean Air", "support@koreanair.com", "+82-2-2656-2001"},
                {"EK11", "Emirates", "support@emirates.com", "+971-600-555555"},
                {"QR12", "Qatar Airways", "support@qatarairways.com", "+974-4022-6000"},
                {"LH13", "Lufthansa", "support@lufthansa.com", "+49-69-86-799-799"},
                {"AF14", "Air France", "support@airfrance.com", "+33-9-69-39-36-54"},
                {"BA15", "British Airways", "support@britishairways.com", "+44-344-493-0787"},
                {"AA16", "American Airlines", "support@aa.com", "+1-800-433-7300"},
                {"DL17", "Delta Air Lines", "support@delta.com", "+1-800-221-1212"},
                {"UA18", "United Airlines", "support@united.com", "+1-800-864-8331"},
                {"QF19", "Qantas", "support@qantas.com", "+61-13-13-13"},
                {"NZ20", "Air New Zealand", "support@airnz.co.nz", "+64-9-357-3000"}
            };

            for (String[] data : airlineData) {
                airlineRepository
                        .findByCode(data[0])
                        .orElseGet(() -> airlineRepository.save(Airline.builder()
                                .code(data[0])
                                .name(data[1])
                                .contactEmail(data[2])
                                .contactPhone(data[3])
                                .build()));
            }

            /*
             * -------------------------------
             * 2️⃣ 20 Airports
             * -------------------------------
             */
            Object[][] airportData = {
                {"SGN", "Tan Son Nhat Intl", "Ho Chi Minh", "Vietnam", 10.8188, 106.6519},
                {"HAN", "Noi Bai Intl", "Ha Noi", "Vietnam", 21.2212, 105.8072},
                {"DAD", "Da Nang Intl", "Da Nang", "Vietnam", 16.0439, 108.1994},
                {"CXR", "Cam Ranh Intl", "Nha Trang", "Vietnam", 11.9981, 109.2193},
                {"PQC", "Phu Quoc Intl", "Phu Quoc", "Vietnam", 10.1698, 103.9931},
                {"SIN", "Changi Airport", "Singapore", "Singapore", 1.3644, 103.9915},
                {"BKK", "Suvarnabhumi Airport", "Bangkok", "Thailand", 13.6900, 100.7501},
                {"KUL", "Kuala Lumpur Intl", "Kuala Lumpur", "Malaysia", 2.7456, 101.7099},
                {"HKG", "Hong Kong Intl", "Hong Kong", "Hong Kong", 22.3080, 113.9185},
                {"HND", "Tokyo Haneda Airport", "Tokyo", "Japan", 35.5494, 139.7798},
                {"ICN", "Incheon Intl", "Seoul", "South Korea", 37.4602, 126.4407},
                {"DXB", "Dubai Intl", "Dubai", "UAE", 25.2532, 55.3657},
                {"DOH", "Hamad Intl", "Doha", "Qatar", 25.2731, 51.6081},
                {"LHR", "London Heathrow", "London", "UK", 51.4700, -0.4543},
                {"CDG", "Charles de Gaulle", "Paris", "France", 49.0097, 2.5479},
                {"FRA", "Frankfurt Airport", "Frankfurt", "Germany", 50.0379, 8.5622},
                {"JFK", "John F. Kennedy Intl", "New York", "USA", 40.6413, -73.7781},
                {"LAX", "Los Angeles Intl", "Los Angeles", "USA", 33.9416, -118.4085},
                {"SYD", "Sydney Kingsford Smith", "Sydney", "Australia", -33.9399, 151.1753},
                {"MEL", "Melbourne Airport", "Melbourne", "Australia", -37.6690, 144.8410}
            };

            for (Object[] data : airportData) {
                airportRepository
                        .findByCode((String) data[0])
                        .orElseGet(() -> airportRepository.save(Airport.builder()
                                .code((String) data[0])
                                .name((String) data[1])
                                .city((String) data[2])
                                .country((String) data[3])
                                .latitude((Double) data[4])
                                .longitude((Double) data[5])
                                .build()));
            }

            /*
             * -------------------------------
             * 3️⃣ 20 Aircrafts
             * -------------------------------
             */
            Airline defaultAirline = airlineRepository.findByCode("VN01").orElseThrow();
            for (int i = 1; i <= 20; i++) {
                final int idx = i;
                String regNum = String.format("VN-A%03d", idx);
                aircraftRepository
                        .findByRegistrationNumber(regNum)
                        .orElseGet(() -> aircraftRepository.save(Aircraft.builder()
                                .model(idx % 2 == 0 ? "Boeing 787-9 Dreamliner" : "Airbus A350-900")
                                .registrationNumber(regNum)
                                .totalSeats(300)
                                .seatConfiguration("{\"economy\":230,\"business\":60,\"first\":10}")
                                .airline(defaultAirline)
                                .build()));
            }

            /*
             * -------------------------------
             * 4️⃣ 20 Flights
             * -------------------------------
             */
            Airport sgn = airportRepository.findByCode("SGN").orElseThrow();
            Airport han = airportRepository.findByCode("HAN").orElseThrow();
            Aircraft aircraftSample =
                    aircraftRepository.findByRegistrationNumber("VN-A001").orElseThrow();

            // Set current baseline timestamp to July 25, 2026
            LocalDateTime currentBaseTime = LocalDateTime.of(2026, 7, 26, 16, 0);

            for (int i = 1; i <= 20; i++) {
                final int idx = i;
                String flightNum = String.format("VN%04d", 1000 + idx);
                flightRepository
                        .findByFlightNumber(flightNum)
                        .orElseGet(() -> flightRepository.save(Flight.builder()
                                .flightNumber(flightNum)
                                .departureTime(currentBaseTime
                                        .plusDays(idx)
                                        .withHour(8)
                                        .withMinute(0))
                                .arrivalTime(currentBaseTime
                                        .plusDays(idx)
                                        .withHour(10)
                                        .withMinute(15))
                                .flightStatus(idx % 3 == 0 ? FlightStatus.SCHEDULED : FlightStatus.DEPARTED)
                                .availableSeats(100 + (idx * 5))
                                .totalSeats(300)
                                .fareRules(
                                        "{\"economy\":{\"price\":150.00},\"business\":{\"price\":400.00},\"first\":{\"price\":800.00}}")
                                .departureAirport(sgn)
                                .destinationAirport(han)
                                .airline(defaultAirline)
                                .aircraft(aircraftSample)
                                .build()));
            }

            /*
             * -------------------------------
             * 5️⃣ 20 Demo Users
             * -------------------------------
             */
            for (int i = 1; i <= 20; i++) {
                final int idx = i;
                String userEmail = String.format("user%02d@example.com", idx);
                userRepository
                        .findByEmail(userEmail)
                        .orElseGet(() -> userRepository.save(User.builder()
                                .email(userEmail)
                                .passwordHash(passwordEncoder.encode("password123"))
                                .firstName("FirstName_" + idx)
                                .lastName("LastName_" + idx)
                                .isActive(true)
                                .build()));
            }

            /*
             * -------------------------------
             * 6️⃣ 20 Bookings with Passengers
             * -------------------------------
             */
            Flight sampleFlight = flightRepository.findByFlightNumber("VN1001").orElseThrow();
            for (int i = 1; i <= 20; i++) {
                String refNote = "BOOKING-REF-" + i;
                if (bookingRepository.findAll().stream().noneMatch(b -> refNote.equals(b.getNotes()))) {

                    Booking booking = Booking.builder()
                            .bookingCode(String.format("BK-DEMO-%04d", i))
                            .flight(sampleFlight)
                            .notes(refNote)
                            .paymentStatus(i % 2 == 0 ? PaymentStatus.PAID : PaymentStatus.PENDING)
                            .status(i % 2 == 0 ? BookingStatus.CONFIRMED : BookingStatus.CREATED)
                            .totalPrice(BigDecimal.valueOf(150.00 * i))
                            .createdAt(currentBaseTime) // Fixed timestamp for current time
                            // context
                            .seatType(i % 2 == 0 ? SeatType.ECONOMY : SeatType.BUSINESS)
                            .build();

                    Passenger passenger = Passenger.builder()
                            .firstName("Passenger")
                            .lastName("User " + i)
                            .passengerType(PassengerType.ADULT)
                            .dateOfBirth(LocalDate.of(1990, (i % 12) + 1, (i % 28) + 1))
                            .passportNumber(String.format("PASS%06d", i))
                            .nationality("VN")
                            .booking(booking)
                            .build();

                    booking.setPassengers(List.of(passenger));
                    bookingRepository.save(booking);
                }
            }

            log.info("✅ ALL 20 DEMO DATASETS Initialized Successfully.");
        };
    }
}
