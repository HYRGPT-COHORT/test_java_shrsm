package com.airplane.ticket.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.airplane.ticket.exception.InvalidBooking;
import com.airplane.ticket.model.Ticket;
import com.airplane.ticket.services.TicketService;

@Controller
@RequestMapping("/tickets")
public class TicketController {

    @Autowired
    private TicketService ticketService;
    @GetMapping
    public String getAllTickets(Model model) {

        model.addAttribute("tickets", ticketService.getAllTickets());

        return "bookingticket";
    }
    @GetMapping("/new")
    public String showTicketForm(Model model) {

        model.addAttribute("ticket", new Ticket());

        return "bookingticket";
    }
    @PostMapping("/save")
    public String addTicket(
            @ModelAttribute("ticket") Ticket ticket,
            RedirectAttributes redirectAttributes) {

        try {
            ticketService.addTicket(ticket);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Ticket booked successfully."
            );

            return "redirect:/tickets";

        } catch (InvalidBooking exception) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    exception.getMessage()
            );

            return "redirect:/tickets/new";
        }
    }
    @GetMapping("/edit/{pnrNo}")
    public String editTicket(
            @PathVariable long pnrNo,
            Model model,
            RedirectAttributes redirectAttributes) {

        try {
            Ticket ticket = ticketService.getTicketByPnr(pnrNo);

            model.addAttribute("ticket", ticket);

            return "bookingticket";

        } catch (InvalidBooking exception) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    exception.getMessage()
            );

            return "redirect:/tickets";
        }
    }
    @PostMapping("/update")
    public String updateTicket(
            @ModelAttribute("ticket") Ticket ticket,
            RedirectAttributes redirectAttributes) {

        try {
            ticketService.updateTicket(ticket);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Ticket updated successfully."
            );

            return "redirect:/tickets";

        } catch (InvalidBooking exception) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    exception.getMessage()
            );

            return "redirect:/tickets/edit/" + ticket.getPnrNo();
        }
    }
    @GetMapping("/view/{pnrNo}")
    public String viewTicket(
            @PathVariable long pnrNo,
            Model model,
            RedirectAttributes redirectAttributes) {

        try {
            Ticket ticket = ticketService.getTicketByPnr(pnrNo);

            model.addAttribute("ticket", ticket);

            return "bookingticket";

        } catch (InvalidBooking exception) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    exception.getMessage()
            );

            return "redirect:/tickets";
        }
    }
    @GetMapping("/booking/{bookingId}")
    public String getTicketsByBookingId(
            @PathVariable long bookingId,
            Model model) {

        model.addAttribute(
                "tickets",
                ticketService.getTicketsByBookingId(bookingId)
        );

        model.addAttribute("bookingId", bookingId);

        return "bookingticket";
    }
    @GetMapping("/delete/{pnrNo}")
    public String deleteTicket(
            @PathVariable long pnrNo,
            RedirectAttributes redirectAttributes) {

        try {
            ticketService.deleteTicketByPnr(pnrNo);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Ticket deleted successfully."
            );

        } catch (InvalidBooking exception) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    exception.getMessage()
            );
        }

        return "redirect:/tickets";
    }
}