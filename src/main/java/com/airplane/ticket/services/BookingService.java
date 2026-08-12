package com.airplane.ticket.services;

import java.util.List;

import com.airplane.ticket.exception.InvalidBooking;
import com.airplane.ticket.model.Booking;

public interface BookingService {

    int addBooking(Booking booking) throws InvalidBooking;

    int updateBooking(Booking booking) throws InvalidBooking;

    boolean deleteBookingById(long bookingId) throws InvalidBooking;

    Booking getBookingById(long bookingId) throws InvalidBooking;

    List<Booking> getAllBookings();

    List<Booking> getBookingsByUserId(long userId);

    List<Booking> getBookingsByFlightId(long flightId);
}