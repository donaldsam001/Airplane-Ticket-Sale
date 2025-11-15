package com.example.AirPlaneTicketSale.Repository;

import com.example.AirPlaneTicketSale.Entity.Permission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PermissionRepository extends JpaRepository<Permission, String> {
}
