package com.airplane.ticket.controller;

import java.util.Locale;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.airplane.ticket.dto.LoginRequest;
import com.airplane.ticket.exception.UserNotFound;
import com.airplane.ticket.model.User;
import com.airplane.ticket.services.UserService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/login")
public class LoginController {

    private final UserService userService;

    public LoginController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String showLoginPage(
            @RequestParam(name = "role", defaultValue = "USER") String role,
            Model model) {

        String requestedRole = normalizeRole(role);

        model.addAttribute("loginRequest", new LoginRequest());
        model.addAttribute("role", requestedRole);

        return "login";
    }

    @PostMapping
    public String login(
            @Valid @ModelAttribute("loginRequest")
            LoginRequest loginRequest,
            BindingResult bindingResult,
            @RequestParam(name = "role", defaultValue = "USER")
            String role,
            Model model,
            HttpSession session) {

        String requestedRole = normalizeRole(role);

        model.addAttribute("role", requestedRole);

        if (bindingResult.hasErrors()) {
            return "login";
        }

        try {
            User loggedInUser = userService.login(
                    loginRequest.getUserName(),
                    loginRequest.getPassword()
            );

            String actualRole = normalizeRole(loggedInUser.getRole());

            if (!requestedRole.equals(actualRole)) {
                model.addAttribute(
                        "errorMessage",
                        "You are not authorized to access this login page."
                );

                return "login";
            }

            session.setAttribute("loggedInUser", loggedInUser);
            session.setAttribute("userRole", actualRole);

            if ("ADMIN".equals(actualRole)) {
                return "redirect:/login/admindashboard";
            }

            return "redirect:/login/userdashboard";

        } catch (UserNotFound exception) {
            model.addAttribute(
                    "errorMessage",
                    "Invalid username or password."
            );

            return "login";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login?role=USER";
    }

    private String normalizeRole(String role) {
        if (role == null || role.trim().isEmpty()) {
            return "USER";
        }

        return role.trim().toUpperCase(Locale.ROOT);
    }
}