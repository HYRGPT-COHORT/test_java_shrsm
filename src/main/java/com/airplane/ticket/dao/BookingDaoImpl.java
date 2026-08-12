package com.airplane.ticket.dao;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.airplane.ticket.exception.InvalidBooking;
import com.airplane.ticket.model.Booking;
import com.airplane.ticket.util.AirplaneQueryMapper;

@Repository
public class BookingDaoImpl implements BookingDao {

    @Autowired
    private JdbcTemplate template;

    private final RowMapper<Booking> rowMapper = (rs, rowNumber) -> {
        Booking booking = new Booking();

        booking.setBookingId(rs.getLong("booking_id"));

        java.sql.Date bookingDate = rs.getDate("booking_date");
        java.sql.Date journeyDate = rs.getDate("journey_date");

        booking.setBookingDate(
                bookingDate != null ? bookingDate.toLocalDate() : null
        );

        booking.setJourneyDate(
                journeyDate != null ? journeyDate.toLocalDate() : null
        );

        booking.setSeats(rs.getInt("seats"));
        booking.setTotalPrice(rs.getDouble("total_price"));
        booking.setStatus(rs.getString("status"));
        booking.setFlightId(rs.getLong("flight_id"));
        booking.setUserId(rs.getLong("user_id"));

        return booking;
    };

    private java.sql.Date toSqlDate(LocalDate date) {
        return date == null ? null : java.sql.Date.valueOf(date);
    }

    @Override
    public int addBooking(Booking booking) throws InvalidBooking {
        return template.update(
                AirplaneQueryMapper.INSERT_BOOKING_QUERY,
                toSqlDate(booking.getBookingDate()),
                toSqlDate(booking.getJourneyDate()),
                booking.getSeats(),
                booking.getTotalPrice(),
                booking.getStatus(),
                booking.getFlightId(),
                booking.getUserId()
        );
    }

    @Override
    public int updateBooking(Booking booking) throws InvalidBooking {
        int rowsCount = template.update(
                AirplaneQueryMapper.UPDATE_BOOKING_QUERY,
                toSqlDate(booking.getBookingDate()),
                toSqlDate(booking.getJourneyDate()),
                booking.getSeats(),
                booking.getTotalPrice(),
                booking.getStatus(),
                booking.getFlightId(),
                booking.getUserId(),
                booking.getBookingId()
        );

        if (rowsCount == 0) {
            throw new InvalidBooking(
                    "Booking with id " + booking.getBookingId() + " not found."
            );
        }

        return rowsCount;
    }

    @Override
    public boolean deleteBookingById(long bookingId) throws InvalidBooking {
        int rowsCount = template.update(
                AirplaneQueryMapper.DELETE_BOOKING_QUERY,
                bookingId
        );

        if (rowsCount == 0) {
            throw new InvalidBooking(
                    "Booking with id " + bookingId + " not found."
            );
        }

        return true;
    }

    @Override
    public Booking getBookingById(long bookingId) throws InvalidBooking {
        List<Booking> bookings = template.query(
                AirplaneQueryMapper.SELECT_BOOKING_BY_ID_QUERY,
                rowMapper,
                bookingId
        );

        if (bookings.isEmpty()) {
            throw new InvalidBooking(
                    "Booking with id " + bookingId + " not found."
            );
        }

        return bookings.get(0);
    }

    @Override
    public List<Booking> getAllBookings() {
        return template.query(
                AirplaneQueryMapper.SELECT_ALL_BOOKINGS_QUERY,
                rowMapper
        );
    }

    @Override
    public List<Booking> getBookingsByUserId(long userId) {
        return template.query(
                AirplaneQueryMapper.SELECT_BOOKINGS_BY_USER_ID_QUERY,
                rowMapper,
                userId
        );
    }
    @Override
    public List<Booking> getBookingsByFlightId(long flightId) {
       return template.query(
              AirplaneQueryMapper.SELECT_BOOKINGS_BY_FLIGHT_ID_QUERY,
                    rowMapper,
                    flightId);
        
    }
}