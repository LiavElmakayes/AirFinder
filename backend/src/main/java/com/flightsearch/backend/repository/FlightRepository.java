package com.flightsearch.backend.repository;

import com.flightsearch.backend.model.Flight;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface FlightRepository extends MongoRepository<Flight, String> {
    
    // Find flights by origin and destination
    List<Flight> findByOriginAndDestination(String origin, String destination);
    
    // Find flights by origin, destination and departure date
    List<Flight> findByOriginAndDestinationAndDepartureTimeBetween(
        String origin, String destination, LocalDateTime startDate, LocalDateTime endDate);
    
    // Find flights by price range
    List<Flight> findByPriceBetween(Double minPrice, Double maxPrice);
    
    // Find flights by airline
    List<Flight> findByAirline(String airline);
    
    // Custom query for complex search
    @Query("{'origin': ?0, 'destination': ?1, 'departureTime': {$gte: ?2, $lte: ?3}, 'price': {$gte: ?4, $lte: ?5}}")
    List<Flight> findFlightsByCriteria(String origin, String destination, 
                                      LocalDateTime startDate, LocalDateTime endDate, 
                                      Double minPrice, Double maxPrice);
    
    // Find flights with available seats
    List<Flight> findByAvailableSeatsGreaterThan(Integer seats);
}
