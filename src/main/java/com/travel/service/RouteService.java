package com.travel.service;

import com.travel.entity.Route;
import com.travel.repository.RouteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class RouteService {
    
    @Autowired
    private RouteRepository routeRepository;
    
    public Route createRoute(Route route) {
        if (route.getAvailableSeats() == null) {
            route.setAvailableSeats(route.getTotalSeats());
        }
        return routeRepository.save(route);
    }
    
    public Route updateRoute(Long id, Route routeDetails) {
        Route route = routeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Route not found"));
        
        route.setOrigin(routeDetails.getOrigin());
        route.setDestination(routeDetails.getDestination());
        route.setDepartureTime(routeDetails.getDepartureTime());
        route.setArrivalTime(routeDetails.getArrivalTime());
        route.setPrice(routeDetails.getPrice());
        route.setTotalSeats(routeDetails.getTotalSeats());
        route.setTransportType(routeDetails.getTransportType());
        
        // Recalculate available seats
        int bookedSeats = route.getTotalSeats() - route.getAvailableSeats();
        route.setAvailableSeats(route.getTotalSeats() - bookedSeats);
        
        return routeRepository.save(route);
    }
    
    public Route getRouteById(Long id) {
        return routeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Route not found"));
    }
    
    public List<Route> getAllRoutes() {
        return routeRepository.findAll();
    }
    
    public List<Route> searchRoutes(String origin, String destination) {
        return routeRepository.findByOriginAndDestination(origin, destination);
    }
    
    public List<Route> searchAvailableRoutes(String origin, String destination, LocalDateTime departureTime) {
        return routeRepository.findAvailableRoutes(origin, destination, departureTime);
    }
    
    public List<Route> getAvailableRoutesAfter(LocalDateTime currentTime) {
        return routeRepository.findAvailableRoutesAfter(currentTime);
    }
    
    public List<Route> getRoutesByTransportType(Route.TransportType transportType) {
        return routeRepository.findByTransportType(transportType);
    }
    
    public List<Route> searchRoutesByLocation(String location) {
        return routeRepository.findByOriginContainingIgnoreCaseOrDestinationContainingIgnoreCase(location, location);
    }
    
    public void deleteRoute(Long id) {
        if (!routeRepository.existsById(id)) {
            throw new RuntimeException("Route not found");
        }
        routeRepository.deleteById(id);
    }
    
    public boolean isRouteAvailable(Long routeId, int requestedSeats) {
        Route route = getRouteById(routeId);
        return route.getAvailableSeats() >= requestedSeats;
    }
    
    public void updateAvailableSeats(Long routeId, int seatsToReserve) {
        Route route = getRouteById(routeId);
        int newAvailableSeats = route.getAvailableSeats() - seatsToReserve;
        if (newAvailableSeats < 0) {
            throw new RuntimeException("Not enough seats available");
        }
        route.setAvailableSeats(newAvailableSeats);
        routeRepository.save(route);
    }
    
    public void releaseSeats(Long routeId, int seatsToRelease) {
        Route route = getRouteById(routeId);
        int newAvailableSeats = route.getAvailableSeats() + seatsToRelease;
        if (newAvailableSeats > route.getTotalSeats()) {
            newAvailableSeats = route.getTotalSeats();
        }
        route.setAvailableSeats(newAvailableSeats);
        routeRepository.save(route);
    }
}
