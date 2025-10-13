package com.example.AirPlaneTicketSale.Repository;

import java.util.List;
import java.util.Optional;

import com.example.AirPlaneTicketSale.Entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    Optional<Booking> findByBookingCode(String bookingCode);

    List<Booking> findByBookedById(Long userId);
}
