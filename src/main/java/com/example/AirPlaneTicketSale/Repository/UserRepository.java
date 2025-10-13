package com.example.AirPlaneTicketSale.Repository;

import java.util.Optional;

import com.example.AirPlaneTicketSale.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}
