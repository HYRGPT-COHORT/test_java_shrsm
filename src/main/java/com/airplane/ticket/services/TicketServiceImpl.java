package com.airplane.ticket.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.airplane.ticket.dao.TicketDao;
import com.airplane.ticket.exception.InvalidBooking;
import com.airplane.ticket.model.Ticket;

@Service
public class TicketServiceImpl implements TicketService {

    @Autowired
    private TicketDao ticketDao;

    @Override
    public int addTicket(Ticket ticket) throws InvalidBooking {
        return ticketDao.addTicket(ticket);
    }

    @Override
    public int updateTicket(Ticket ticket) throws InvalidBooking {
        return ticketDao.updateTicket(ticket);
    }

    @Override
    public boolean deleteTicketByPnr(long pnrNo) throws InvalidBooking {
        return ticketDao.deleteTicketByPnr(pnrNo);
    }

    @Override
    public Ticket getTicketByPnr(long pnrNo) throws InvalidBooking {
        return ticketDao.getTicketByPnr(pnrNo);
    }

    @Override
    public List<Ticket> getAllTickets() {
        return ticketDao.getAllTickets();
    }

    @Override
    public List<Ticket> getTicketsByBookingId(long bookingId) {
        return ticketDao.getTicketsByBookingId(bookingId);
    }
}