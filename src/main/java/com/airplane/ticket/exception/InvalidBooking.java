package com.airplane.ticket.exception;

import com.airplane.ticket.model.Booking;

public class InvalidBooking extends Exception {

    private static final long serialVersionUID = 1L;

    private final Booking booking;

    public InvalidBooking(String message) {
        this(message, null);
    }

    public InvalidBooking(String message, Booking booking) {
        super(message);
        this.booking = booking;
    }

    public Booking getBooking() {
        return booking;
    }
}