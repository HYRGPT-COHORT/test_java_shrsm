package com.airplane.ticket.dao;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.airplane.ticket.dto.FlightSearch;
import com.airplane.ticket.exception.DuplicateFlight;
import com.airplane.ticket.exception.FlightNotFound;
import com.airplane.ticket.model.Flight;
import com.airplane.ticket.util.AirplaneQueryMapper;

@Repository
public class FlightDaoImpl implements FlightDao {

    private final JdbcTemplate template;

    private final RowMapper<Flight> rowMapper = (rs, rowNumber) -> {
        Flight flight = new Flight();

        flight.setFlightId(rs.getLong("flight_id"));
        flight.setFlightNumber(rs.getString("flight_number"));
        flight.setSource(rs.getString("source"));
        flight.setDestination(rs.getString("destination"));
        flight.setDepartureTime(rs.getString("departure_time"));
        flight.setArrivalTime(rs.getString("arrival_time"));
        flight.setCapacity(rs.getInt("capacity"));
        flight.setPricePerSeat(rs.getDouble("price_per_seat"));

        return flight;
    };

    public FlightDaoImpl(JdbcTemplate template) {
        this.template = template;
    }

    @Override
    public int addFlight(Flight flight) throws DuplicateFlight {
        Integer existingCount = template.queryForObject(
                AirplaneQueryMapper.SELECT_FLIGHT_COUNT_BY_NUMBER_QUERY,
                Integer.class,
                flight.getFlightNumber()
        );

        if (existingCount != null && existingCount > 0) {
            throw new DuplicateFlight(
                    "Flight with number " + flight.getFlightNumber()
                            + " already exists."
            );
        }

        return template.update(
                AirplaneQueryMapper.INSERT_FLIGHT_QUERY,
                flight.getFlightNumber(),
                flight.getSource(),
                flight.getDestination(),
                flight.getDepartureTime(),
                flight.getArrivalTime(),
                flight.getCapacity(),
                flight.getPricePerSeat()
        );
    }

    @Override
    public int updateFlight(Flight flight) throws FlightNotFound {
        int rowsCount = template.update(
                AirplaneQueryMapper.UPDATE_FLIGHT_QUERY,
                flight.getFlightNumber(),
                flight.getSource(),
                flight.getDestination(),
                flight.getDepartureTime(),
                flight.getArrivalTime(),
                flight.getCapacity(),
                flight.getPricePerSeat(),
                flight.getFlightId()
        );

        if (rowsCount == 0) {
            throw new FlightNotFound(
                    "Flight with ID " + flight.getFlightId()
                            + " not found."
            );
        }

        return rowsCount;
    }

    @Override
    public boolean deleteFlightById(long flightId)
            throws FlightNotFound {

        int rowsCount = template.update(
                AirplaneQueryMapper.DELETE_FLIGHT_QUERY,
                flightId
        );

        if (rowsCount == 0) {
            throw new FlightNotFound(
                    "Flight with ID " + flightId
                            + " not found."
            );
        }

        return true;
    }

    @Override
    public Flight getFlightById(long flightId)
            throws FlightNotFound {

        List<Flight> flights = template.query(
                AirplaneQueryMapper.SELECT_FLIGHT_BY_ID_QUERY,
                rowMapper,
                flightId
        );

        if (flights.isEmpty()) {
            throw new FlightNotFound(
                    "Flight with ID " + flightId
                            + " not found."
            );
        }

        return flights.get(0);
    }

    @Override
    public List<Flight> getAllFlights() {
        return template.query(
                AirplaneQueryMapper.SELECT_ALL_FLIGHTS_QUERY,
                rowMapper
        );
    }

    @Override
    public List<Flight> searchFlights(FlightSearch searchRequest) {
        return template.query(
                AirplaneQueryMapper.SEARCH_FLIGHTS_QUERY,
                rowMapper,
                searchRequest.getSource(),
                searchRequest.getDestination()
        );
    }
}