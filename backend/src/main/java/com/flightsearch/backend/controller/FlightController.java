package com.flightsearch.backend.controller;

import com.flightsearch.backend.model.Flight;
import com.flightsearch.backend.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@RestController
@RequestMapping("/api/flights")
@CrossOrigin(origins = "*") // Allow frontend to connect
public class FlightController {
    
    @Autowired
    private FlightService flightService;
    
    // Get all flights
    @GetMapping
    public ResponseEntity<List<Flight>> getAllFlights() {
        List<Flight> flights = flightService.getAllFlights();
        return ResponseEntity.ok(flights);
    }
    
    // Get flight by ID
    @GetMapping("/{id}")
    public ResponseEntity<Flight> getFlightById(@PathVariable String id) {
        return flightService.getFlightById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    // Create new flight
    @PostMapping
    public ResponseEntity<Flight> createFlight(@RequestBody Flight flight) {
        Flight createdFlight = flightService.createFlight(flight);
        return ResponseEntity.ok(createdFlight);
    }
    
    // Update flight
    @PutMapping("/{id}")
    public ResponseEntity<Flight> updateFlight(@PathVariable String id, @RequestBody Flight flightDetails) {
        Flight updatedFlight = flightService.updateFlight(id, flightDetails);
        if (updatedFlight != null) {
            return ResponseEntity.ok(updatedFlight);
        }
        return ResponseEntity.notFound().build();
    }
    
    // Delete flight
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFlight(@PathVariable String id) {
        if (flightService.deleteFlight(id)) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
    
    // Search flights by origin and destination
    @GetMapping("/search")
    public ResponseEntity<List<Flight>> searchFlights(
            @RequestParam String origin,
            @RequestParam String destination) {
        List<Flight> flights = flightService.searchFlights(origin, destination);
        return ResponseEntity.ok(flights);
    }
    
    // Search flights with date range
    @GetMapping("/search/advanced")
    public ResponseEntity<List<Flight>> searchFlightsAdvanced(
            @RequestParam String origin,
            @RequestParam String destination,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice) {
        
        LocalDateTime start = null;
        LocalDateTime end = null;
        DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
        
        if (startDate != null && !startDate.isEmpty()) {
            start = LocalDateTime.parse(startDate, formatter);
        }
        if (endDate != null && !endDate.isEmpty()) {
            end = LocalDateTime.parse(endDate, formatter);
        }
        
        List<Flight> flights = flightService.advancedSearch(origin, destination, start, end, minPrice, maxPrice);
        return ResponseEntity.ok(flights);
    }
    
    // Search flights by price range
    @GetMapping("/search/price")
    public ResponseEntity<List<Flight>> searchFlightsByPrice(
            @RequestParam Double minPrice,
            @RequestParam Double maxPrice) {
        List<Flight> flights = flightService.searchFlightsByPriceRange(minPrice, maxPrice);
        return ResponseEntity.ok(flights);
    }
    
    // Search flights by airline
    @GetMapping("/search/airline")
    public ResponseEntity<List<Flight>> searchFlightsByAirline(@RequestParam String airline) {
        List<Flight> flights = flightService.searchFlightsByAirline(airline);
        return ResponseEntity.ok(flights);
    }
}
