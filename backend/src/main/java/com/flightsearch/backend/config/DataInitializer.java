package com.flightsearch.backend.config;

import com.flightsearch.backend.model.Flight;
import com.flightsearch.backend.repository.FlightRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

// Temporarily disabled for testing without MongoDB
// @Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private FlightRepository flightRepository;
    
    @Override
    public void run(String... args) throws Exception {
        // Temporarily disabled - MongoDB not running
        System.out.println("DataInitializer temporarily disabled - MongoDB not running");
        
        // // Clear existing data
        // flightRepository.deleteAll();
        
        // // Create sample flights
        // Flight flight1 = new Flight(
        //     "New York", "London", 
        //     LocalDateTime.now().plusDays(1).withHour(10).withMinute(0), 
        //     LocalDateTime.now().plusDays(1).withHour(22).withMinute(0),
        //     "British Airways", 850.0, 150
        // );
        
        // Flight flight2 = new Flight(
        //     "London", "Paris", 
        //     LocalDateTime.now().plusDays(2).withHour(14).withMinute(30), 
        //     LocalDateTime.now().plusDays(2).withHour(17).withMinute(0),
        //     "Air France", 320.0, 200
        // );
        
        // Flight flight3 = new Flight(
        //     "Paris", "Tokyo", 
        //     LocalDateTime.now().plusDays(3).withHour(9).withMinute(15), 
        //     LocalDateTime.now().plusDays(3).withHour(6).withMinute(45),
        //     "Japan Airlines", 1200.0, 180
        // );
        
        // Flight flight4 = new Flight(
        //     "Tokyo", "New York", 
        //     LocalDateTime.now().plusDays(4).withHour(11).withMinute(0), 
        //     LocalDateTime.now().plusDays(4).withHour(8).withMinute(30),
        //     "American Airlines", 1100.0, 120
        // );
        
        // Flight flight5 = new Flight(
        //     "New York", "Los Angeles", 
        //     LocalDateTime.now().plusDays(1).withHour(16).withMinute(0), 
        //     LocalDateTime.now().plusDays(1).withHour(19).withMinute(30),
        //     "Delta Airlines", 450.0, 250
        // );
        
        // // Save all flights
        // flightRepository.saveAll(Arrays.asList(flight1, flight2, flight3, flight4, flight5));
        
        // System.out.println("Sample flight data initialized successfully!");
        // System.out.println("Total flights created: " + flightRepository.count());
    }
}
