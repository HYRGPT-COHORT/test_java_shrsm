package com.airplane.ticket.exception;

import com.airplane.ticket.model.Flight;

public class DuplicateFlight extends Exception {

    private static final long serialVersionUID = 1L;

    private final Flight flight;

    public DuplicateFlight(String message) {
        this(message, null);
    }

    public DuplicateFlight(String message, Flight flight) {
        super(message);
        this.flight = flight;
    }

    public Flight getFlight() {
        return flight;
    }
}