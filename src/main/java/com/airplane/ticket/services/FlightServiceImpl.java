package com.airplane.ticket.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.airplane.ticket.dao.FlightDao;
import com.airplane.ticket.dto.FlightSearch;
//import com.airplane.ticket.dto.FlightSearch;
import com.airplane.ticket.exception.DuplicateFlight;
import com.airplane.ticket.exception.FlightNotFound;
import com.airplane.ticket.model.Flight;

@Service
public class FlightServiceImpl implements FlightService {

    @Autowired
    private FlightDao flightDao;

    @Override
    public int addFlight(Flight flight) throws DuplicateFlight {
        return flightDao.addFlight(flight);
    }

    @Override
    public int updateFlight(Flight flight) throws FlightNotFound {
        return flightDao.updateFlight(flight);
    }

    @Override
    public boolean deleteFlightById(long flightId) throws FlightNotFound {
        return flightDao.deleteFlightById(flightId);
    }

    @Override
    public Flight getFlightById(long flightId) throws FlightNotFound {
        return flightDao.getFlightById(flightId);
    }

    @Override
    public List<Flight> getAllFlights() {
        return flightDao.getAllFlights();
    }

    @Override
    public List<Flight> searchFlights(FlightSearch searchRequest) {
        return flightDao.searchFlights(searchRequest);
    }
}