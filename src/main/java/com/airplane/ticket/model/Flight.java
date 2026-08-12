package com.airplane.ticket.model;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class Flight {

    @Min(value = 0, message = "Flight ID cannot be negative.")
    private long flightId;

    @NotBlank(message = "Flight number is required.")
    @Size(max = 50, message = "Flight number cannot exceed 50 characters.")
    private String flightNumber;

    @NotBlank(message = "Source is required.")
    @Size(max = 50, message = "Source cannot exceed 50 characters.")
    private String source;

    @NotBlank(message = "Destination is required.")
    @Size(max = 50, message = "Destination cannot exceed 50 characters.")
    private String destination;

    @NotNull(message = "Flight date is required.")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate flightDate;

    @NotBlank(message = "Departure time is required.")
    @Size(max = 50, message = "Departure time cannot exceed 50 characters.")
    private String departureTime;

    @NotBlank(message = "Arrival time is required.")
    @Size(max = 50, message = "Arrival time cannot exceed 50 characters.")
    private String arrivalTime;

    @Min(value = 1, message = "Capacity must be at least 1.")
    private int capacity;

    @DecimalMin(value = "0.01", message = "Price per seat must be greater than 0.")
    @Digits(
            integer = 10,
            fraction = 2,
            message = "Price must contain up to 10 whole digits and 2 decimals."
    )
    private double pricePerSeat;

    public Flight() {
    }

    public Flight(
            long flightId,
            String flightNumber,
            String source,
            String destination,
            String departureTime,
            String arrivalTime,
            int capacity,
            double pricePerSeat) {

        this.flightId = flightId;
        this.flightNumber = flightNumber;
        this.source = source;
        this.destination = destination;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.capacity = capacity;
        this.pricePerSeat = pricePerSeat;
    }

    public Flight(
            long flightId,
            String flightNumber,
            String source,
            String destination,
            LocalDate flightDate,
            String departureTime,
            String arrivalTime,
            int capacity,
            double pricePerSeat) {

        this.flightId = flightId;
        this.flightNumber = flightNumber;
        this.source = source;
        this.destination = destination;
        this.flightDate = flightDate;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.capacity = capacity;
        this.pricePerSeat = pricePerSeat;
    }

    public long getFlightId() {
        return flightId;
    }

    public void setFlightId(long flightId) {
        this.flightId = flightId;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public LocalDate getFlightDate() {
        return flightDate;
    }

    public void setFlightDate(LocalDate flightDate) {
        this.flightDate = flightDate;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public double getPricePerSeat() {
        return pricePerSeat;
    }

    public void setPricePerSeat(double pricePerSeat) {
        this.pricePerSeat = pricePerSeat;
    }
}