package com.travel.repository;

import com.travel.entity.Route;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface RouteRepository extends JpaRepository<Route, Long> {
    
    List<Route> findByOriginAndDestination(String origin, String destination);
    
    List<Route> findByOriginAndDestinationAndDepartureTimeBetween(
            String origin, String destination, LocalDateTime startDate, LocalDateTime endDate);
    
    List<Route> findByTransportType(Route.TransportType transportType);
    
    @Query("SELECT r FROM Route r WHERE r.origin = :origin AND r.destination = :destination " +
           "AND r.departureTime >= :departureTime AND r.availableSeats > 0")
    List<Route> findAvailableRoutes(@Param("origin") String origin, 
                                   @Param("destination") String destination, 
                                   @Param("departureTime") LocalDateTime departureTime);
    
    @Query("SELECT r FROM Route r WHERE r.availableSeats > 0 AND r.departureTime >= :currentTime")
    List<Route> findAvailableRoutesAfter(@Param("currentTime") LocalDateTime currentTime);
    
    List<Route> findByOriginContainingIgnoreCaseOrDestinationContainingIgnoreCase(String origin, String destination);
}
