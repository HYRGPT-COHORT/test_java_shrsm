package com.airplane.ticket.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.airplane.ticket.exception.DuplicateFlight;
import com.airplane.ticket.exception.FlightNotFound;
import com.airplane.ticket.model.Flight;
import com.airplane.ticket.services.FlightService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/admin/flights")
public class AdminFlightController {

    private final FlightService flightService;

    public AdminFlightController(FlightService flightService) {
        this.flightService = flightService;
    }

    @GetMapping
    public String showManageFlightsPage(
            HttpSession session,
            Model model) {

        if (!isAdmin(session)) {
            return "redirect:/login?role=ADMIN";
        }

        model.addAttribute("flight", new Flight());
        model.addAttribute("flights", flightService.getAllFlights());

        return "manageflight";
    }

    @PostMapping("/save")
    public String saveFlight(
            @Valid @ModelAttribute("flight") Flight flight,
            BindingResult bindingResult,
            HttpSession session,
            Model model) {

        if (!isAdmin(session)) {
            return "redirect:/login?role=ADMIN";
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("flights", flightService.getAllFlights());
            return "manageflight";
        }

        try {
            if (flight.getFlightId() > 0) {
                flightService.updateFlight(flight);
                model.addAttribute(
                        "successMessage",
                        "Flight updated successfully.");
            } else {
                flightService.addFlight(flight);
                model.addAttribute(
                        "successMessage",
                        "Flight added successfully.");
            }

            return "redirect:/admin/flights";

        } catch (DuplicateFlight | FlightNotFound e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("flights", flightService.getAllFlights());
            return "manageflight";
        }
    }

    @GetMapping("/edit")
    public String editFlight(
            @RequestParam("flightId") long flightId,
            HttpSession session,
            Model model) {

        if (!isAdmin(session)) {
            return "redirect:/login?role=ADMIN";
        }

        try {
            Flight flight = flightService.getFlightById(flightId);

            model.addAttribute("flight", flight);
            model.addAttribute("flights", flightService.getAllFlights());

            return "manageflight";

        } catch (FlightNotFound e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("flight", new Flight());
            model.addAttribute("flights", flightService.getAllFlights());

            return "manageflight";
        }
    }

    @PostMapping("/delete")
    public String deleteFlight(
            @RequestParam("flightId") long flightId,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        if (!isAdmin(session)) {
            return "redirect:/login?role=ADMIN";
        }

        try {
            flightService.deleteFlightById(flightId);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Flight deleted successfully.");

        } catch (FlightNotFound e) {
            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    e.getMessage());
        }

        return "redirect:/admin/flights";
    }

    private boolean isAdmin(HttpSession session) {
        Object userRole = session.getAttribute("userRole");

        return userRole != null
                && "ADMIN".equalsIgnoreCase(userRole.toString());
    }
}