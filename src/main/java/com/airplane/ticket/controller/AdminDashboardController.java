package com.airplane.ticket.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.airplane.ticket.model.User;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/login")
public class AdminDashboardController {

    @GetMapping("/admindashboard")
    public String showAdminDashboard(HttpSession session) {

        User loggedInUser =
                (User) session.getAttribute("loggedInUser");

        String userRole =
                (String) session.getAttribute("userRole");

        if (loggedInUser == null
                || !"ADMIN".equalsIgnoreCase(userRole)) {

            return "redirect:/login?role=ADMIN";
        }

        return "admindashboard";
    }
}