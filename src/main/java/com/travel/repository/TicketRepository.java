package com.travel.repository;

import com.travel.entity.Booking;
import com.travel.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {
    
    List<Ticket> findByBooking(Booking booking);
    
    Optional<Ticket> findByTicketNumber(String ticketNumber);
    
    List<Ticket> findByStatus(Ticket.TicketStatus status);
    
    @Query("SELECT t FROM Ticket t WHERE t.booking.user.id = :userId")
    List<Ticket> findByUserId(@Param("userId") Long userId);
    
    @Query("SELECT t FROM Ticket t WHERE t.booking.route.id = :routeId AND t.status = 'ACTIVE'")
    List<Ticket> findActiveTicketsByRoute(@Param("routeId") Long routeId);
    
    @Query("SELECT COUNT(t) FROM Ticket t WHERE t.booking.route.id = :routeId AND t.status = 'ACTIVE'")
    Long countActiveTicketsByRoute(@Param("routeId") Long routeId);
    
    List<Ticket> findByPassengerNameContainingIgnoreCase(String passengerName);
    
    List<Ticket> findByPassengerEmail(String passengerEmail);
}
