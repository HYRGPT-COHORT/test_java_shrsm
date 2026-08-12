package com.airplane.ticket.model;

import java.time.LocalDate;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class Booking {

    @Min(value = 1, message = "Booking ID must be positive.")
    private long bookingId;

    @NotNull(message = "Booking date is required.")
    private LocalDate bookingDate;

    @NotNull(message = "Journey date is required.")
    private LocalDate journeyDate;

    @Min(value = 1, message = "Number of seats must be at least 1.")
    private int seats;

    @DecimalMin(value = "0.01", message = "Total price must be greater than 0.")
    @Digits(integer = 10, fraction = 2, message = "Total price must contain up to 10 whole digits and 2 decimals.")
    private double totalPrice;

    @NotBlank(message = "Booking status is required.")
    @Size(max = 50, message = "Status cannot exceed 50 characters.")
    private String status;

    @Min(value = 1, message = "Flight ID must be positive.")
    private long flightId;

    @Min(value = 1, message = "User ID must be positive.")
    private long userId;

    public Booking() {
        super();
    }

    public Booking(long bookingId, LocalDate bookingDate, LocalDate journeyDate,
        int seats, double totalPrice, String status,
                   long flightId, long userId) {
        this.bookingId = bookingId;
        this.bookingDate = bookingDate;
        this.journeyDate = journeyDate;
        this.seats = seats;
        this.totalPrice = totalPrice;
        this.status = status;
        this.flightId = flightId;
        this.userId = userId;
    }

    public long getBookingId() {
        return bookingId;
    }

    public void setBookingId(long bookingId) {
        this.bookingId = bookingId;
    }

    public LocalDate getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(LocalDate bookingDate) {
        this.bookingDate = bookingDate;
    }

    public LocalDate getJourneyDate() {
        return journeyDate;
    }

    public void setJourneyDate(LocalDate journeyDate) {
        this.journeyDate = journeyDate;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public long getFlightId() {
        return flightId;
    }

    public void setFlightId(long flightId) {
        this.flightId = flightId;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }
}
