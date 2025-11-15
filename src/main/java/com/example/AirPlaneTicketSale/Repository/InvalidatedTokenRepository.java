package com.example.AirPlaneTicketSale.Repository;

import com.example.AirPlaneTicketSale.Entity.InValidatedToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface  InvalidatedTokenRepository extends JpaRepository<InValidatedToken, String> {
}
