package com.travel.service;

import com.travel.entity.Booking;
import com.travel.entity.Route;
import com.travel.entity.User;
import com.travel.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BookingService {
    
    @Autowired
    private BookingRepository bookingRepository;
    
    @Autowired
    private RouteService routeService;
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private TicketService ticketService;
    
    public Booking createBooking(Long userId, Long routeId, Integer numberOfSeats, 
                                String passengerName, String passengerEmail, String passengerPhone) {
        
        User user = userService.getUserById(userId);
        Route route = routeService.getRouteById(routeId);
        
        // Check if route is available
        if (!routeService.isRouteAvailable(routeId, numberOfSeats)) {
            throw new RuntimeException("Not enough seats available");
        }
        
        // Calculate total price
        BigDecimal totalPrice = route.getPrice().multiply(BigDecimal.valueOf(numberOfSeats));
        
        // Create booking
        Booking booking = new Booking(user, route, numberOfSeats, totalPrice);
        booking = bookingRepository.save(booking);
        
        // Reserve seats
        routeService.updateAvailableSeats(routeId, numberOfSeats);
        
        // Create tickets
        for (int i = 0; i < numberOfSeats; i++) {
            String seatNumber = generateSeatNumber(route, i);
            ticketService.createTicket(booking, passengerName, passengerEmail, passengerPhone, seatNumber);
        }
        
        return booking;
    }
    
    public Booking confirmBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        
        if (booking.getStatus() != Booking.BookingStatus.PENDING) {
            throw new RuntimeException("Booking cannot be confirmed");
        }
        
        booking.setStatus(Booking.BookingStatus.CONFIRMED);
        booking.setPaymentStatus(Booking.PaymentStatus.PAID);
        
        return bookingRepository.save(booking);
    }
    
    public Booking cancelBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        
        if (booking.getStatus() == Booking.BookingStatus.CANCELLED) {
            throw new RuntimeException("Booking is already cancelled");
        }
        
        if (booking.getStatus() == Booking.BookingStatus.COMPLETED) {
            throw new RuntimeException("Cannot cancel completed booking");
        }
        
        booking.setStatus(Booking.BookingStatus.CANCELLED);
        
        // Release seats
        routeService.releaseSeats(booking.getRoute().getId(), booking.getNumberOfSeats());
        
        // Cancel tickets
        ticketService.cancelTicketsByBooking(booking);
        
        return bookingRepository.save(booking);
    }
    
    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
    }
    
    public Booking getBookingByReference(String bookingReference) {
        return bookingRepository.findByBookingReference(bookingReference)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
    }
    
    public List<Booking> getUserBookings(Long userId) {
        User user = userService.getUserById(userId);
        return bookingRepository.findByUser(user);
    }
    
    public List<Booking> getUserBookingsByStatus(Long userId, Booking.BookingStatus status) {
        User user = userService.getUserById(userId);
        return bookingRepository.findByUserAndStatus(user, status);
    }
    
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
    
    public List<Booking> getBookingsByStatus(Booking.BookingStatus status) {
        return bookingRepository.findByStatus(status);
    }
    
    public List<Booking> getBookingsByPaymentStatus(Booking.PaymentStatus paymentStatus) {
        return bookingRepository.findByPaymentStatus(paymentStatus);
    }
    
    public void deleteBooking(Long id) {
        if (!bookingRepository.existsById(id)) {
            throw new RuntimeException("Booking not found");
        }
        bookingRepository.deleteById(id);
    }
    
    private String generateSeatNumber(Route route, int index) {
        String prefix = route.getTransportType().name().substring(0, 1);
        return prefix + String.format("%03d", index + 1);
    }
    
    public List<Booking> getBookingsByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return bookingRepository.findByUserAndBookingDateBetween(
                userService.getUserById(1L), startDate, endDate); // This needs to be fixed for proper user context
    }
}
