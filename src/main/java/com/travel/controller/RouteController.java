package com.travel.controller;

import com.travel.entity.Route;
import com.travel.service.RouteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/routes")
@CrossOrigin(origins = "*")
public class RouteController {
    
    @Autowired
    private RouteService routeService;
    
    @PostMapping
    public ResponseEntity<?> createRoute(@Valid @RequestBody Route route) {
        try {
            Route createdRoute = routeService.createRoute(route);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdRoute);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getRouteById(@PathVariable Long id) {
        try {
            Route route = routeService.getRouteById(id);
            return ResponseEntity.ok(route);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping
    public ResponseEntity<List<Route>> getAllRoutes() {
        List<Route> routes = routeService.getAllRoutes();
        return ResponseEntity.ok(routes);
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<Route>> searchRoutes(
            @RequestParam String origin,
            @RequestParam String destination) {
        List<Route> routes = routeService.searchRoutes(origin, destination);
        return ResponseEntity.ok(routes);
    }
    
    @GetMapping("/search-available")
    public ResponseEntity<List<Route>> searchAvailableRoutes(
            @RequestParam String origin,
            @RequestParam String destination,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime departureTime) {
        List<Route> routes = routeService.searchAvailableRoutes(origin, destination, departureTime);
        return ResponseEntity.ok(routes);
    }
    
    @GetMapping("/available")
    public ResponseEntity<List<Route>> getAvailableRoutes(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime currentTime) {
        List<Route> routes = routeService.getAvailableRoutesAfter(currentTime);
        return ResponseEntity.ok(routes);
    }
    
    @GetMapping("/transport-type/{transportType}")
    public ResponseEntity<List<Route>> getRoutesByTransportType(@PathVariable Route.TransportType transportType) {
        List<Route> routes = routeService.getRoutesByTransportType(transportType);
        return ResponseEntity.ok(routes);
    }
    
    @GetMapping("/search-location")
    public ResponseEntity<List<Route>> searchRoutesByLocation(@RequestParam String location) {
        List<Route> routes = routeService.searchRoutesByLocation(location);
        return ResponseEntity.ok(routes);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateRoute(@PathVariable Long id, @Valid @RequestBody Route routeDetails) {
        try {
            Route updatedRoute = routeService.updateRoute(id, routeDetails);
            return ResponseEntity.ok(updatedRoute);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteRoute(@PathVariable Long id) {
        try {
            routeService.deleteRoute(id);
            return ResponseEntity.ok().body("Route deleted successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/{id}/availability")
    public ResponseEntity<?> checkRouteAvailability(@PathVariable Long id, @RequestParam int seats) {
        try {
            boolean available = routeService.isRouteAvailable(id, seats);
            return ResponseEntity.ok(available);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
