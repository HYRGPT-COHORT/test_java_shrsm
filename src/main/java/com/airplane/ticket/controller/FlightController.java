package com.airplane.ticket.controller;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.airplane.ticket.exception.DuplicateFlight;
import com.airplane.ticket.exception.FlightNotFound;
import com.airplane.ticket.model.Flight;
import com.airplane.ticket.services.FlightService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/flight")
public class FlightController {

    private final FlightService flightService;

    public FlightController(FlightService flightService) {
        this.flightService = flightService;
    }

    /*
     * Admin clicking Manage Flights goes to /flight.
     * Regular users are redirected to flight search.
     */
    @GetMapping({"", "/"})
    public String flightHome(HttpSession session) {
        if (isAdmin(session)) {
            return "redirect:/flight/manage";
        }

        return "redirect:/flight/search";
    }

    /*
     * Displays the flight search page.
     */
    @GetMapping("/search")
    public String showSearchPage(Model model) {
        model.addAttribute("searchRequest", new com.airplane.ticket.dto.FlightSearch());
        model.addAttribute("flights", Collections.emptyList());
        model.addAttribute("searched", false);

        return "searchflight";
    }

    /*
     * Processes the flight search form.
     */
    @PostMapping("/search")
    public String searchFlights(
            @ModelAttribute("searchRequest")
            com.airplane.ticket.dto.FlightSearch searchRequest,
            Model model) {

        List<Flight> flights = flightService.searchFlights(searchRequest);

        model.addAttribute("searchRequest", searchRequest);
        model.addAttribute("flights", flights);
        model.addAttribute("searched", true);

        return "searchflight";
    }

    /*
     * Displays the admin CRUD page.
     */
    @GetMapping("/manage")
    public String manageFlights(Model model, HttpSession session) {
        if (!isAdmin(session)) {
            return "redirect:/login?role=ADMIN";
        }

        loadManagePage(model, new Flight());

        return "manageflight";
    }

    /*
     * Opens an existing flight in edit mode.
     */
    @GetMapping("/edit/{flightId}")
    public String editFlight(
            @PathVariable long flightId,
            Model model,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        if (!isAdmin(session)) {
            return "redirect:/login?role=ADMIN";
        }

        try {
            Flight flight = flightService.getFlightById(flightId);
            loadManagePage(model, flight);

            return "manageflight";

        } catch (FlightNotFound e) {
            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    e.getMessage()
            );

            return "redirect:/flight/manage";
        }
    }

    /*
     * Creates a new flight or updates an existing flight.
     *
     * flightId = 0 means create.
     * flightId > 0 means update.
     */
    @PostMapping("/save")
    public String saveFlight(
            @ModelAttribute("flight") Flight flight,
            Model model,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        if (!isAdmin(session)) {
            return "redirect:/login?role=ADMIN";
        }

        try {
            if (flight.getFlightId() > 0) {
                flightService.updateFlight(flight);

                redirectAttributes.addFlashAttribute(
                        "successMessage",
                        "Flight updated successfully."
                );
            } else {
                flightService.addFlight(flight);

                redirectAttributes.addFlashAttribute(
                        "successMessage",
                        "Flight created successfully."
                );
            }

            return "redirect:/flight/manage";

        } catch (DuplicateFlight | FlightNotFound e) {
            model.addAttribute("errorMessage", e.getMessage());
            loadManagePage(model, flight);

            return "manageflight";
        }
    }

    /*
     * Deletes a flight.
     */
    @PostMapping("/delete/{flightId}")
    public String deleteFlight(
            @PathVariable long flightId,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        if (!isAdmin(session)) {
            return "redirect:/login?role=ADMIN";
        }

        try {
            flightService.deleteFlightById(flightId);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Flight deleted successfully."
            );

        } catch (FlightNotFound e) {
            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    e.getMessage()
            );
        }

        return "redirect:/flight/manage";
    }

    private void loadManagePage(Model model, Flight flight) {
        model.addAttribute("flight", flight);
        model.addAttribute("flights", flightService.getAllFlights());
    }

    private boolean isAdmin(HttpSession session) {
        Object role = session.getAttribute("userRole");

        return role != null
                && "ADMIN".equalsIgnoreCase(role.toString());
    }
}