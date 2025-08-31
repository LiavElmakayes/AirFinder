package com.flightsearch.backend.service;

import com.flightsearch.backend.model.Flight;
import com.flightsearch.backend.repository.FlightRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class FlightService {
    
    @Autowired
    private FlightRepository flightRepository;
    
    // Get all flights
    public List<Flight> getAllFlights() {
        return flightRepository.findAll();
    }
    
    // Get flight by ID
    public Optional<Flight> getFlightById(String id) {
        return flightRepository.findById(id);
    }
    
    // Create new flight
    public Flight createFlight(Flight flight) {
        return flightRepository.save(flight);
    }
    
    // Update flight
    public Flight updateFlight(String id, Flight flightDetails) {
        Optional<Flight> flight = flightRepository.findById(id);
        if (flight.isPresent()) {
            Flight existingFlight = flight.get();
            existingFlight.setOrigin(flightDetails.getOrigin());
            existingFlight.setDestination(flightDetails.getDestination());
            existingFlight.setDepartureTime(flightDetails.getDepartureTime());
            existingFlight.setArrivalTime(flightDetails.getArrivalTime());
            existingFlight.setAirline(flightDetails.getAirline());
            existingFlight.setPrice(flightDetails.getPrice());
            existingFlight.setAvailableSeats(flightDetails.getAvailableSeats());
            return flightRepository.save(existingFlight);
        }
        return null;
    }
    
    // Delete flight
    public boolean deleteFlight(String id) {
        if (flightRepository.existsById(id)) {
            flightRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    // Search flights by origin and destination
    public List<Flight> searchFlights(String origin, String destination) {
        return flightRepository.findByOriginAndDestination(origin, destination);
    }
    
    // Search flights with date range
    public List<Flight> searchFlightsWithDateRange(String origin, String destination, 
                                                  LocalDateTime startDate, LocalDateTime endDate) {
        return flightRepository.findByOriginAndDestinationAndDepartureTimeBetween(
            origin, destination, startDate, endDate);
    }
    
    // Search flights by price range
    public List<Flight> searchFlightsByPriceRange(Double minPrice, Double maxPrice) {
        return flightRepository.findByPriceBetween(minPrice, maxPrice);
    }
    
    // Search flights by airline
    public List<Flight> searchFlightsByAirline(String airline) {
        return flightRepository.findByAirline(airline);
    }
    
    // Advanced search with multiple criteria
    public List<Flight> advancedSearch(String origin, String destination, 
                                      LocalDateTime startDate, LocalDateTime endDate,
                                      Double minPrice, Double maxPrice) {
        return flightRepository.findFlightsByCriteria(
            origin, destination, startDate, endDate, minPrice, maxPrice);
    }
}
