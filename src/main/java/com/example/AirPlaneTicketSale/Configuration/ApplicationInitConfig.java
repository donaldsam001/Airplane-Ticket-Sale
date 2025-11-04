package com.example.AirPlaneTicketSale.Configuration;


import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import com.example.AirPlaneTicketSale.Constant.PredefinedRole;
import com.example.AirPlaneTicketSale.Entity.Permission;
import com.example.AirPlaneTicketSale.Entity.Role;
import com.example.AirPlaneTicketSale.Entity.User;
import com.example.AirPlaneTicketSale.Repository.PermissionRepository;
import com.example.AirPlaneTicketSale.Repository.RoleRepository;
import com.example.AirPlaneTicketSale.Repository.UserRepository;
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
                        .name(PredefinedRole.USER_ROLE)
                        .description("User role")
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
                permissionRepository.findById(p[0])
                        .orElseGet(() -> permissionRepository.save(new Permission(p[0], p[1])));
            }

            // Reload from DB for association
            Map<String, Permission> allPermissions = permissionRepository.findAll()
                    .stream().collect(Collectors.toMap(Permission::getName, p -> p));

            // 3️⃣ Define role-permission mapping
            Map<String, Set<String>> rolePerms = new LinkedHashMap<>();
            rolePerms.put("ADMIN", Set.of(
                    "USER_MANAGE", "FLIGHT_VIEW", "FLIGHT_EDIT", "BOOKING_CREATE",
                    "BOOKING_EDIT", "TICKET_ISSUE", "PAYMENT_PROCESS", "REPORT_VIEW",
                    "CONFIG_EDIT", "LOG_VIEW", "PROMO_MANAGE", "SELF_MANAGE"
            ));

            rolePerms.put("MANAGER", Set.of(
                    "FLIGHT_VIEW", "FLIGHT_EDIT", "BOOKING_CREATE", "BOOKING_EDIT",
                    "TICKET_ISSUE", "PAYMENT_PROCESS", "REPORT_VIEW", "PROMO_MANAGE", "SELF_MANAGE"
            ));

            rolePerms.put("SALES_AGENT", Set.of(
                    "FLIGHT_VIEW", "BOOKING_CREATE", "BOOKING_EDIT",
                    "TICKET_ISSUE", "PAYMENT_PROCESS", "REPORT_VIEW", "SELF_MANAGE"
            ));

            rolePerms.put("CUSTOMER", Set.of(
                    "FLIGHT_VIEW", "BOOKING_CREATE", "BOOKING_EDIT",
                    "PAYMENT_PROCESS", "SELF_MANAGE"
            ));

            rolePerms.put("SYSTEM", Set.of(
                    "FLIGHT_VIEW", "FLIGHT_EDIT", "BOOKING_CREATE", "BOOKING_EDIT",
                    "TICKET_ISSUE", "PAYMENT_PROCESS", "REPORT_VIEW", "LOG_VIEW"
            ));

            // 4️⃣ Save roles with assigned permissions
            for (Map.Entry<String, Set<String>> entry : rolePerms.entrySet()) {
                String roleName = entry.getKey();
                Set<Permission> perms = entry.getValue().stream()
                        .map(allPermissions::get)
                        .collect(Collectors.toSet());

                Role role = roleRepository.findById(roleName)
                        .orElse(new Role(roleName, roleName + " role", new HashSet<>()));

                role.setPermissions(perms);
                roleRepository.save(role);
            }

            System.out.println("✅ Roles and permissions initialized successfully.");
        };
    }
}
