package com.airplane.ticket.dao;

import java.util.List;

import com.airplane.ticket.exception.InvalidBooking;
import com.airplane.ticket.model.Ticket;

public interface TicketDao {

    int addTicket(Ticket ticket) throws InvalidBooking;

    int updateTicket(Ticket ticket) throws InvalidBooking;

    boolean deleteTicketByPnr(long pnrNo) throws InvalidBooking;

    Ticket getTicketByPnr(long pnrNo) throws InvalidBooking;

    List<Ticket> getAllTickets();

    List<Ticket> getTicketsByBookingId(long bookingId);

}