package com.example.AirPlaneTicketSale.Repository;

import java.util.List;
import java.util.Optional;

import com.example.AirPlaneTicketSale.Entity.Booking;
import com.example.AirPlaneTicketSale.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    Optional<Booking> findByBookingCode(String bookingCode);

    @Query(
            """
	SELECT b FROM Booking b
	JOIN b.flight f
	JOIN f.aircraft a
	JOIN f.airline al
	JOIN f.departureAirport dep
	WHERE (:airlineCode IS NULL OR al.code = :airlineCode)
	AND (:aircraftCode IS NULL OR a.registrationNumber = :aircraftCode)
	AND (:airportCode IS NULL OR dep.code = :airportCode)
	AND (:flightNumber IS NULL OR f.flightNumber = :flightNumber)
""")
    List<Booking> findByFilters(
            @Param("airlineCode") String airlineCode,
            @Param("aircraftCode") String aircraftCode,
            @Param("airportCode") String airportCode,
            @Param("flightNumber") String flightNumber);

    List<Booking> findByBookedById(Long userId);

    List<Booking> findByBookedBy(User user);
}
