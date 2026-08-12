package com.airplane.ticket.services;

import java.util.List;

import com.airplane.ticket.dto.FlightSearch;
import com.airplane.ticket.exception.DuplicateFlight;
import com.airplane.ticket.exception.FlightNotFound;
import com.airplane.ticket.model.Flight;

public interface FlightService {

    int addFlight(Flight flight) throws DuplicateFlight;

    int updateFlight(Flight flight) throws FlightNotFound;

    boolean deleteFlightById(long flightId) throws FlightNotFound;

    Flight getFlightById(long flightId) throws FlightNotFound;

    List<Flight> getAllFlights();

    List<Flight> searchFlights(FlightSearch searchRequest);
}