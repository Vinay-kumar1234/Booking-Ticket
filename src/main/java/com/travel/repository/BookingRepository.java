package com.travel.repository;

import com.travel.entity.Booking;
import com.travel.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    
    List<Booking> findByUser(User user);
    
    List<Booking> findByUserAndStatus(User user, Booking.BookingStatus status);
    
    Optional<Booking> findByBookingReference(String bookingReference);
    
    @Query("SELECT b FROM Booking b WHERE b.user = :user AND b.bookingDate >= :startDate AND b.bookingDate <= :endDate")
    List<Booking> findByUserAndBookingDateBetween(@Param("user") User user, 
                                                 @Param("startDate") LocalDateTime startDate, 
                                                 @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT b FROM Booking b WHERE b.status = :status AND b.paymentStatus = :paymentStatus")
    List<Booking> findByStatusAndPaymentStatus(@Param("status") Booking.BookingStatus status, 
                                               @Param("paymentStatus") Booking.PaymentStatus paymentStatus);
    
    @Query("SELECT COUNT(b) FROM Booking b WHERE b.route.id = :routeId AND b.status = 'CONFIRMED'")
    Long countConfirmedBookingsByRoute(@Param("routeId") Long routeId);

    @Query("SELECT COUNT(b) FROM Booking b WHERE b.route.id = :routeId AND b.status = 'CONFIRMED' AND b.bookingDate >= :start AND b.bookingDate <= :end")
    Long countConfirmedBookingsByRouteAndDateBetween(@Param("routeId") Long routeId,
                                                     @Param("start") java.time.LocalDateTime start,
                                                     @Param("end") java.time.LocalDateTime end);
    
    List<Booking> findByStatus(Booking.BookingStatus status);
    
    List<Booking> findByPaymentStatus(Booking.PaymentStatus paymentStatus);
}
