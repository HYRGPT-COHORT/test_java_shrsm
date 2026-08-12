package com.airplane.ticket.dao;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.airplane.ticket.exception.InvalidBooking;
import com.airplane.ticket.model.Ticket;
import com.airplane.ticket.util.AirplaneQueryMapper;

@Repository
public class TicketDaoImpl implements TicketDao {

    @Autowired
    private JdbcTemplate template;

    private final RowMapper<Ticket> rowMapper = (rs, rowNumber) -> {
        Ticket ticket = new Ticket();

        ticket.setPnrNo(rs.getLong("pnr_no"));
        ticket.setPassengerName(rs.getString("passenger_name"));
        ticket.setGender(rs.getString("gender"));
        ticket.setAge(rs.getInt("age"));

        java.sql.Date journeyDate = rs.getDate("journey_date");

        ticket.setJourneyDate(
                journeyDate != null ? journeyDate.toLocalDate() : null
        );

        ticket.setSeatNo(rs.getString("seat_no"));
        ticket.setBookingId(rs.getLong("booking_id"));
        ticket.setStatus(rs.getString("status"));

        return ticket;
    };

    private java.sql.Date toSqlDate(LocalDate date) {
        return date == null ? null : java.sql.Date.valueOf(date);
    }

    @Override
    public int addTicket(Ticket ticket) throws InvalidBooking {
        return template.update(
                AirplaneQueryMapper.INSERT_TICKET_QUERY,
                ticket.getPnrNo(),
                ticket.getPassengerName(),
                ticket.getGender(),
                ticket.getAge(),
                toSqlDate(ticket.getJourneyDate()),
                ticket.getSeatNo(),
                ticket.getBookingId(),
                ticket.getStatus()
        );
    }

    @Override
    public int updateTicket(Ticket ticket) throws InvalidBooking {
        int rowsCount = template.update(
                AirplaneQueryMapper.UPDATE_TICKET_QUERY,
                ticket.getPassengerName(),
                ticket.getGender(),
                ticket.getAge(),
                toSqlDate(ticket.getJourneyDate()),
                ticket.getSeatNo(),
                ticket.getBookingId(),
                ticket.getStatus(),
                ticket.getPnrNo()
        );

        if (rowsCount == 0) {
            throw new InvalidBooking(
                    "Ticket with PNR " + ticket.getPnrNo() + " not found."
            );
        }

        return rowsCount;
    }

    @Override
    public boolean deleteTicketByPnr(long pnrNo) throws InvalidBooking {
        int rowsCount = template.update(
                AirplaneQueryMapper.DELETE_TICKET_QUERY,
                pnrNo
        );

        if (rowsCount == 0) {
            throw new InvalidBooking(
                    "Ticket with PNR " + pnrNo + " not found."
            );
        }

        return true;
    }

    @Override
    public Ticket getTicketByPnr(long pnrNo) throws InvalidBooking {
        List<Ticket> tickets = template.query(
                AirplaneQueryMapper.SELECT_TICKET_BY_PNR_QUERY,
                rowMapper,
                pnrNo
        );

        if (tickets.isEmpty()) {
            throw new InvalidBooking(
                    "Ticket with PNR " + pnrNo + " not found."
            );
        }

        return tickets.get(0);
    }

    @Override
    public List<Ticket> getAllTickets() {
        return template.query(
                AirplaneQueryMapper.SELECT_ALL_TICKETS_QUERY,
                rowMapper
        );
    }

    @Override
    public List<Ticket> getTicketsByBookingId(long bookingId) {
        return template.query(
                AirplaneQueryMapper.SELECT_TICKETS_BY_BOOKING_ID_QUERY,
                rowMapper,
                bookingId
        );
    }
}