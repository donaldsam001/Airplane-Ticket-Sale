package com.example.AirPlaneTicketSale.Repository;

import com.example.AirPlaneTicketSale.Entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<Role, String> {
}
