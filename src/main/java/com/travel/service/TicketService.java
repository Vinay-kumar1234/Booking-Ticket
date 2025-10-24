package com.travel.service;

import com.travel.entity.Booking;
import com.travel.entity.Ticket;
import com.travel.repository.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class TicketService {
    
    @Autowired
    private TicketRepository ticketRepository;
    
    public Ticket createTicket(Booking booking, String passengerName, String passengerEmail, String passengerPhone, String seatNumber) {
        Ticket ticket = new Ticket(booking, passengerName, passengerEmail, passengerPhone, seatNumber);
        return ticketRepository.save(ticket);
    }
    
    public Ticket updateTicket(Long id, Ticket ticketDetails) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));
        
        ticket.setPassengerName(ticketDetails.getPassengerName());
        ticket.setPassengerEmail(ticketDetails.getPassengerEmail());
        ticket.setPassengerPhone(ticketDetails.getPassengerPhone());
        ticket.setSeatNumber(ticketDetails.getSeatNumber());
        
        return ticketRepository.save(ticket);
    }
    
    public Ticket getTicketById(Long id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));
    }
    
    public Ticket getTicketByNumber(String ticketNumber) {
        return ticketRepository.findByTicketNumber(ticketNumber)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));
    }
    
    public List<Ticket> getTicketsByBooking(Booking booking) {
        return ticketRepository.findByBooking(booking);
    }
    
    public List<Ticket> getUserTickets(Long userId) {
        return ticketRepository.findByUserId(userId);
    }
    
    public List<Ticket> getTicketsByStatus(Ticket.TicketStatus status) {
        return ticketRepository.findByStatus(status);
    }
    
    public List<Ticket> getActiveTicketsByRoute(Long routeId) {
        return ticketRepository.findActiveTicketsByRoute(routeId);
    }
    
    public List<Ticket> searchTicketsByPassengerName(String passengerName) {
        return ticketRepository.findByPassengerNameContainingIgnoreCase(passengerName);
    }
    
    public List<Ticket> searchTicketsByPassengerEmail(String passengerEmail) {
        return ticketRepository.findByPassengerEmail(passengerEmail);
    }
    
    public Ticket cancelTicket(Long ticketId) {
        Ticket ticket = getTicketById(ticketId);
        
        if (ticket.getStatus() == Ticket.TicketStatus.CANCELLED) {
            throw new RuntimeException("Ticket is already cancelled");
        }
        
        if (ticket.getStatus() == Ticket.TicketStatus.USED) {
            throw new RuntimeException("Cannot cancel used ticket");
        }
        
        ticket.setStatus(Ticket.TicketStatus.CANCELLED);
        return ticketRepository.save(ticket);
    }
    
    public Ticket useTicket(Long ticketId) {
        Ticket ticket = getTicketById(ticketId);
        
        if (ticket.getStatus() != Ticket.TicketStatus.ACTIVE) {
            throw new RuntimeException("Ticket is not active");
        }
        
        ticket.setStatus(Ticket.TicketStatus.USED);
        return ticketRepository.save(ticket);
    }
    
    public void cancelTicketsByBooking(Booking booking) {
        List<Ticket> tickets = getTicketsByBooking(booking);
        for (Ticket ticket : tickets) {
            if (ticket.getStatus() == Ticket.TicketStatus.ACTIVE) {
                ticket.setStatus(Ticket.TicketStatus.CANCELLED);
                ticketRepository.save(ticket);
            }
        }
    }
    
    public void deleteTicket(Long id) {
        if (!ticketRepository.existsById(id)) {
            throw new RuntimeException("Ticket not found");
        }
        ticketRepository.deleteById(id);
    }
    
    public Long getActiveTicketCountByRoute(Long routeId) {
        return ticketRepository.countActiveTicketsByRoute(routeId);
    }
}
