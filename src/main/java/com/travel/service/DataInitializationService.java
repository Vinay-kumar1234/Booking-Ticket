package com.travel.service;

import com.travel.entity.Route;
import com.travel.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class DataInitializationService implements CommandLineRunner {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private RouteService routeService;
    
    @Override
    public void run(String... args) throws Exception {
        initializeData();
    }
    
    private void initializeData() {
        // Create admin user
        try {
            User admin = new User("admin", "admin@travel.com", "admin123", "Administrator");
            admin.setRole(User.Role.ADMIN);
            userService.createUser(admin);
            System.out.println("Admin user created successfully");
        } catch (Exception e) {
            System.out.println("Admin user already exists or error occurred: " + e.getMessage());
        }
        
        // Create sample routes
        createSampleRoutes();
    }
    
    private void createSampleRoutes() {
        LocalDateTime now = LocalDateTime.now();
        
        // Bus routes
        try {
            Route route1 = new Route("New York", "Boston", 
                now.plusDays(1).withHour(8).withMinute(0), 
                now.plusDays(1).withHour(12).withMinute(0), 
                new BigDecimal("45.00"), 50, Route.TransportType.BUS);
            routeService.createRoute(route1);
            
            Route route2 = new Route("Los Angeles", "San Francisco", 
                now.plusDays(2).withHour(9).withMinute(30), 
                now.plusDays(2).withHour(15).withMinute(30), 
                new BigDecimal("65.00"), 40, Route.TransportType.BUS);
            routeService.createRoute(route2);
        } catch (Exception e) {
            System.out.println("Sample bus routes already exist or error occurred: " + e.getMessage());
        }
        
        // Train routes
        try {
            Route route3 = new Route("Chicago", "Detroit", 
                now.plusDays(1).withHour(14).withMinute(0), 
                now.plusDays(1).withHour(18).withMinute(30), 
                new BigDecimal("85.00"), 200, Route.TransportType.TRAIN);
            routeService.createRoute(route3);
            
            Route route4 = new Route("Seattle", "Portland", 
                now.plusDays(3).withHour(10).withMinute(0), 
                now.plusDays(3).withHour(13).withMinute(45), 
                new BigDecimal("55.00"), 150, Route.TransportType.TRAIN);
            routeService.createRoute(route4);
        } catch (Exception e) {
            System.out.println("Sample train routes already exist or error occurred: " + e.getMessage());
        }
        
        // Flight routes
        try {
            Route route5 = new Route("Miami", "Orlando", 
                now.plusDays(1).withHour(11).withMinute(0), 
                now.plusDays(1).withHour(12).withMinute(30), 
                new BigDecimal("120.00"), 180, Route.TransportType.FLIGHT);
            routeService.createRoute(route5);
            
            Route route6 = new Route("Denver", "Las Vegas", 
                now.plusDays(2).withHour(16).withMinute(0), 
                now.plusDays(2).withHour(17).withMinute(45), 
                new BigDecimal("95.00"), 160, Route.TransportType.FLIGHT);
            routeService.createRoute(route6);
        } catch (Exception e) {
            System.out.println("Sample flight routes already exist or error occurred: " + e.getMessage());
        }
        
        // Ferry routes
        try {
            Route route7 = new Route("Seattle", "Victoria", 
                now.plusDays(4).withHour(8).withMinute(0), 
                now.plusDays(4).withHour(11).withMinute(30), 
                new BigDecimal("75.00"), 300, Route.TransportType.FERRY);
            routeService.createRoute(route7);
        } catch (Exception e) {
            System.out.println("Sample ferry routes already exist or error occurred: " + e.getMessage());
        }
        
        System.out.println("Sample routes created successfully");
    }
}
