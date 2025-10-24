package com.travel.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.travel.repository.BookingRepository;
import com.travel.entity.Route;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class FlowService {

    @Autowired
    private BookingRepository bookingRepository;

    /**
     * Estimate passenger flow for a route on a given date
     * based on confirmed bookings for that route on that date and total seats.
     */
    public FlowEstimate estimateFlow(Route route, LocalDate date) {
        LocalDateTime start = date.atStartOfDay();
        LocalDateTime end = date.atTime(23,59,59);

        Long confirmed = bookingRepository.countConfirmedBookingsByRouteAndDateBetween(route.getId(), start, end);
        if (confirmed == null) confirmed = 0L;

        int totalSeats = route.getTotalSeats() != null ? route.getTotalSeats() : 0;

        double ratio = totalSeats == 0 ? 0.0 : (double) confirmed / (double) totalSeats;

        String level;
        if (ratio >= 0.75) level = "HIGH";
        else if (ratio >= 0.35) level = "MEDIUM";
        else level = "LOW";

        return new FlowEstimate(level, confirmed, totalSeats);
    }

    public static class FlowEstimate {
        private String level;
        private Long confirmedBookings;
        private Integer totalSeats;

        public FlowEstimate(String level, Long confirmedBookings, Integer totalSeats) {
            this.level = level;
            this.confirmedBookings = confirmedBookings;
            this.totalSeats = totalSeats;
        }

        public String getLevel() { return level; }
        public Long getConfirmedBookings() { return confirmedBookings; }
        public Integer getTotalSeats() { return totalSeats; }
    }
}
