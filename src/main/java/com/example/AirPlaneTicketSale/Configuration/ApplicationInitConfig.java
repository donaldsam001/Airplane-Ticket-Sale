package com.example.AirPlaneTicketSale.Configuration;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import com.example.AirPlaneTicketSale.Constant.PredefinedRole;
import com.example.AirPlaneTicketSale.DTO.Enums.FlightStatus;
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
            BookingRepository bookingRepository,
            PasswordEncoder passwordEncoder) {
        return args -> {
            log.info("Initializing DEMO data...");

            /* -------------------------------
             * 1️⃣ Airline
             * ------------------------------- */
            var airline = airlineRepository
                    .findByCode("VN01")
                    .orElseGet(() -> airlineRepository.save(Airline.builder()
                            .name("Vietnam Airways")
                            .code("VN01")
                            .contactEmail("support@vietnamairways.com")
                            .contactPhone("+84-02-09-1945")
                            .build()));

            /* -------------------------------
             * 2️⃣ Airports
             * ------------------------------- */
            var tsn = airportRepository
                    .findByCode("TSN")
                    .orElseGet(() -> airportRepository.save(Airport.builder()
                            .code("TSN")
                            .name("Tan Son Nhat International Airport")
                            .city("Ho Chi Minh")
                            .country("Vietnam")
                            .latitude(35.690)
                            .longitude(200.950)
                            .build()));

            var nb = airportRepository
                    .findByCode("NB")
                    .orElseGet(() -> airportRepository.save(Airport.builder()
                            .code("NB")
                            .name("Noi Bai International Airport")
                            .city("Ha Noi")
                            .country("Vietnam")
                            .latitude(25.690)
                            .longitude(100.950)
                            .build()));

            /* -------------------------------
             * 3️⃣ Aircraft
             * ------------------------------- */
            var aircraft = aircraftRepository
                    .findByRegistrationNumber("AA-AB")
                    .orElseGet(() -> aircraftRepository.save(Aircraft.builder()
                            .model("Boeing 105-77V")
                            .registrationNumber("AA-AB")
                            .totalSeats(300)
                            .seatConfiguration("{\"economy\":230,\"business\":60,\"first\":10}")
                            .airline(airline)
                            .build()));

            /* -------------------------------
             * 4️⃣ Flight
             * ------------------------------- */
            var flight = flightRepository
                    .findByFlightNumber("VN10011")
                    .orElseGet(() -> flightRepository.save(Flight.builder()
                            .flightNumber("VN10011")
                            .departureTime(LocalDateTime.parse("2025-11-01T08:30:00"))
                            .arrivalTime(LocalDateTime.parse("2025-11-01T14:50:00"))
                            //                                    .basePrice(BigDecimal.valueOf(220.00))
                            .flightStatus(FlightStatus.DEPARTED)
                            .availableSeats(123)
                            .fareRules(
                                    "{\"economy\":{\"price\":180.00},\"business\":{\"price\":450.00},\"first\":{\"price\":950.00}}")
                            .departureAirport(tsn)
                            .destinationAirport(nb)
                            .airline(airline)
                            .aircraft(aircraft)
                            .totalSeats(300)
                            .build()));

            /* -------------------------------
             * 5️⃣ Demo user (alice)
             * ------------------------------- */
            //            var alice = userRepository.findByEmail("alice001@example.com")
            //                    .orElseGet(() -> userRepository.save(
            //                            User.builder()
            //                                    .email("alice001@example.com")
            //                                    .passwordHash(passwordEncoder.encode("123456"))
            //                                    .firstName("Alice")
            //                                    .lastName("TestUser")
            //                                    .isActive(true)
            //                                    .build()
            //                    ));

            /* -------------------------------
             * 6️⃣ Booking + Passengers
             * ------------------------------- */

            //            boolean bookingExists = bookingRepository.findBy("2PERSON-test01").isPresent();

            //            if (!bookingExists) {

            //                Booking booking = Booking.builder()
            //
            //                        .flight(flight)
            //                        .notes("2PERSON-test01")
            //                        .paymentStatus("PENDING")
            //                        .status("CREATED")
            //                        .totalPrice(0.0)
            //                        .build();
            //
            //                Passenger p1 = Passenger.builder()
            //                        .firstName("Joywsing")
            //                        .lastName("Hangwings")
            //                        .passengerType("ADULT")
            //                        .dateOfBirth(LocalDate.parse("1990-05-15"))
            //                        .passportNumber("AE1234567890")
            //                        .nationality("TQ")
            //                        .booking(booking)
            //                        .build();
            //
            //                Passenger p2 = Passenger.builder()
            //                        .firstName("Luffy")
            //                        .lastName("Mokey")
            //                        .passengerType("ADULT")
            //                        .dateOfBirth(LocalDate.parse("1990-06-05"))
            //                        .passportNumber("AE01234567890")
            //                        .nationality("BZ")
            //                        .booking(booking)
            //                        .build();
            //
            //                booking.setPassengers(Set.of(p1, p2));
            //
            //                bookingRepository.save(booking);
            //            }

            log.info("✅ DEMO DATA initialized successfully.");
        };
    }
}
