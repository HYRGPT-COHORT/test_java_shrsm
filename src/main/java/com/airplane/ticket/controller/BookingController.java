package com.airplane.ticket.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.airplane.ticket.exception.FlightNotFound;
import com.airplane.ticket.exception.InvalidBooking;
import com.airplane.ticket.model.Booking;
import com.airplane.ticket.model.Flight;
import com.airplane.ticket.model.User;
import com.airplane.ticket.services.BookingService;
import com.airplane.ticket.services.FlightService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;
    private final FlightService flightService;

    public BookingController(
            BookingService bookingService,
            FlightService flightService) {

        this.bookingService = bookingService;
        this.flightService = flightService;
    }

    @GetMapping("/new")
    public String showBookingPage(
            @RequestParam("flightId") long flightId,
            HttpSession session,
            Model model) {

        User loggedInUser =
                (User) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return "redirect:/login?role=USER";
        }

        try {
            Flight flight = flightService.getFlightById(flightId);

            model.addAttribute("flight", flight);
            model.addAttribute("today", LocalDate.now());

            return "booking";

        } catch (FlightNotFound e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "redirect:/flight/search";
        }
    }

    @PostMapping("/create")
    public String createBooking(
            @RequestParam("flightId") long flightId,
            @RequestParam("journeyDate") LocalDate journeyDate,
            @RequestParam("seats") int seats,
            HttpSession session,
            Model model,
            RedirectAttributes redirectAttributes) {

        User loggedInUser =
                (User) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return "redirect:/login?role=USER";
        }

        try {
            Flight flight = flightService.getFlightById(flightId);

            if (journeyDate.isBefore(LocalDate.now())) {
                model.addAttribute(
                        "errorMessage",
                        "Journey date cannot be in the past.");

                model.addAttribute("flight", flight);
                return "booking";
            }

            if (seats < 1) {
                model.addAttribute(
                        "errorMessage",
                        "You must select at least one seat.");

                model.addAttribute("flight", flight);
                return "booking";
            }

            if (seats > flight.getCapacity()) {
                model.addAttribute(
                        "errorMessage",
                        "Only " + flight.getCapacity()
                                + " seats are available.");

                model.addAttribute("flight", flight);
                return "booking";
            }

            double totalPrice =
                    seats * flight.getPricePerSeat();

            Booking booking = new Booking();

            booking.setBookingDate(LocalDate.now());
            booking.setJourneyDate(journeyDate);
            booking.setSeats(seats);
            booking.setTotalPrice(totalPrice);
            booking.setStatus("CONFIRMED");
            booking.setFlightId(flightId);
            booking.setUserId(loggedInUser.getUserId());

            bookingService.addBooking(booking);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Booking created successfully.");

            return "redirect:/bookings/user";

        } catch (FlightNotFound | InvalidBooking e) {
            model.addAttribute(
                    "errorMessage",
                    e.getMessage());

            try {
                model.addAttribute(
                        "flight",
                        flightService.getFlightById(flightId));
            } catch (FlightNotFound ignored) {
                return "redirect:/flight/search";
            }

            return "booking";
        }
    }

    @GetMapping("/user")
    public String viewMyBookings(
            HttpSession session,
            Model model) {

        User loggedInUser =
                (User) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return "redirect:/login?role=USER";
        }

        List<Booking> bookings =
                bookingService.getBookingsByUserId(
                        loggedInUser.getUserId());

        model.addAttribute("bookings", bookings);

        return "view-booking";
    }
}