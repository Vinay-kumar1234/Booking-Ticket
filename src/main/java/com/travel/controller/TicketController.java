package com.travel.controller;

import com.travel.entity.Ticket;
import com.travel.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
@CrossOrigin(origins = "*")
public class TicketController {
    
    @Autowired
    private TicketService ticketService;
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getTicketById(@PathVariable Long id) {
        try {
            Ticket ticket = ticketService.getTicketById(id);
            return ResponseEntity.ok(ticket);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/number/{ticketNumber}")
    public ResponseEntity<?> getTicketByNumber(@PathVariable String ticketNumber) {
        try {
            Ticket ticket = ticketService.getTicketByNumber(ticketNumber);
            return ResponseEntity.ok(ticket);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Ticket>> getUserTickets(@PathVariable Long userId) {
        try {
            List<Ticket> tickets = ticketService.getUserTickets(userId);
            return ResponseEntity.ok(tickets);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Ticket>> getTicketsByStatus(@PathVariable Ticket.TicketStatus status) {
        List<Ticket> tickets = ticketService.getTicketsByStatus(status);
        return ResponseEntity.ok(tickets);
    }
    
    @GetMapping("/route/{routeId}/active")
    public ResponseEntity<List<Ticket>> getActiveTicketsByRoute(@PathVariable Long routeId) {
        List<Ticket> tickets = ticketService.getActiveTicketsByRoute(routeId);
        return ResponseEntity.ok(tickets);
    }
    
    @GetMapping("/search/passenger-name")
    public ResponseEntity<List<Ticket>> searchTicketsByPassengerName(@RequestParam String passengerName) {
        List<Ticket> tickets = ticketService.searchTicketsByPassengerName(passengerName);
        return ResponseEntity.ok(tickets);
    }
    
    @GetMapping("/search/passenger-email")
    public ResponseEntity<List<Ticket>> searchTicketsByPassengerEmail(@RequestParam String passengerEmail) {
        List<Ticket> tickets = ticketService.searchTicketsByPassengerEmail(passengerEmail);
        return ResponseEntity.ok(tickets);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateTicket(@PathVariable Long id, @Valid @RequestBody Ticket ticketDetails) {
        try {
            Ticket updatedTicket = ticketService.updateTicket(id, ticketDetails);
            return ResponseEntity.ok(updatedTicket);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @PutMapping("/{id}/cancel")
    public ResponseEntity<?> cancelTicket(@PathVariable Long id) {
        try {
            Ticket ticket = ticketService.cancelTicket(id);
            return ResponseEntity.ok(ticket);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @PutMapping("/{id}/use")
    public ResponseEntity<?> useTicket(@PathVariable Long id) {
        try {
            Ticket ticket = ticketService.useTicket(id);
            return ResponseEntity.ok(ticket);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTicket(@PathVariable Long id) {
        try {
            ticketService.deleteTicket(id);
            return ResponseEntity.ok().body("Ticket deleted successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/route/{routeId}/count")
    public ResponseEntity<Long> getActiveTicketCountByRoute(@PathVariable Long routeId) {
        Long count = ticketService.getActiveTicketCountByRoute(routeId);
        return ResponseEntity.ok(count);
    }
}
