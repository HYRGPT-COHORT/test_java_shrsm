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

import com.airplane.ticket.exception.UserAlreadyExist;
import com.airplane.ticket.exception.UserNotFound;
import com.airplane.ticket.model.User;
import com.airplane.ticket.services.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    // Opens register.jsp
    @GetMapping("/register")
    public String showRegisterPage(Model model) {

        model.addAttribute("user", new User());

        return "register";
    }

    // Processes registration form
    @PostMapping("/register")
    public String registerUser(
            @ModelAttribute("user") User user,
            Model model,
            RedirectAttributes redirectAttributes) {

        // New users are registered as normal users
        if (user.getRole() == null || user.getRole().isBlank()) {
            user.setRole("USER");
        }

        try {
            userService.addUser(user);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Registration successful. Please login."
            );

            return "redirect:/login?role=USER";

        } catch (UserAlreadyExist exception) {

            model.addAttribute(
                    "errorMessage",
                    exception.getMessage()
            );

            return "register";
        }
    }

    // Displays all users for admin
    @GetMapping
    public String getAllUsers(Model model) {

        model.addAttribute(
                "users",
                userService.getAllUsers()
        );

        return "admindashboard";
    }

    // Opens update.jsp
    @GetMapping("/edit/{email}")
    public String showUpdatePage(
            @PathVariable String email,
            Model model) {

        try {
            User user = userService.getUserByUserName(email);

            model.addAttribute("user", user);

            return "update";

        } catch (UserNotFound exception) {

            model.addAttribute(
                    "errorMessage",
                    exception.getMessage()
            );

            return "admindashboard";
        }
    }

    // Processes user update
    @PostMapping("/update")
    public String updateUser(
            @ModelAttribute("user") User user,
            RedirectAttributes redirectAttributes) {

        try {
            userService.updateUser(user);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "User updated successfully."
            );

            return "redirect:/users";

        } catch (UserNotFound exception) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    exception.getMessage()
            );

            return "redirect:/users";
        }
    }

    // Deletes a user by email
    @GetMapping("/delete/{email}")
    public String deleteUser(
            @PathVariable String email,
            RedirectAttributes redirectAttributes) {

        try {
            userService.deleteUserByUserName(email);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "User deleted successfully."
            );

        } catch (UserNotFound exception) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    exception.getMessage()
            );
        }

        return "redirect:/users";
    }

    // Opens update.jsp for the currently logged-in user
    @GetMapping("/profile")
    public String showProfile(
            HttpSession session,
            Model model) {

        User loggedInUser =
                (User) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return "redirect:/login?role=USER";
        }

        model.addAttribute("user", loggedInUser);

        return "update";
    }
}