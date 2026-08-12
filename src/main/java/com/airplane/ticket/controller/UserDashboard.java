package com.airplane.ticket.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.airplane.ticket.model.User;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/login")
public class UserDashboard {

    @GetMapping("/user-dashboard")
    public String showUserDashboard(
            HttpSession session,
            Model model) {

        User loggedInUser =
                (User) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return "redirect:/login";
        }

        model.addAttribute("user", loggedInUser);

        return "user-dashboard";
    }
}