package com.airplane.ticket.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.airplane.ticket.dao.BookingDao;
import com.airplane.ticket.exception.InvalidBooking;
import com.airplane.ticket.model.Booking;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingDao bookingDao;

    @Override
    public int addBooking(Booking booking) throws InvalidBooking {
        return bookingDao.addBooking(booking);
    }

    @Override
    public int updateBooking(Booking booking) throws InvalidBooking {
        return bookingDao.updateBooking(booking);
    }

    @Override
    public boolean deleteBookingById(long bookingId) throws InvalidBooking {
        return bookingDao.deleteBookingById(bookingId);
    }

    @Override
    public Booking getBookingById(long bookingId) throws InvalidBooking {
        return bookingDao.getBookingById(bookingId);
    }

    @Override
    public List<Booking> getAllBookings() {
        return bookingDao.getAllBookings();
    }

    @Override
    public List<Booking> getBookingsByUserId(long userId) {
        return bookingDao.getBookingsByUserId(userId);
    }

    @Override
    public List<Booking> getBookingsByFlightId(long flightId) {
        return bookingDao.getBookingsByFlightId(flightId);
    }
}