package com.airplane.ticket.exception;

public class FlightNotFound extends Exception {

    private static final long serialVersionUID = 1L;

    private final Long flightId;

    public FlightNotFound(String message) {
        this(message, null);
    }

    public FlightNotFound(String message, Long flightId) {
        super(message);
        this.flightId = flightId;
    }

    public Long getFlightId() {
        return flightId;
    }
}