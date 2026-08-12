package com.airplane.ticket.model;

import java.time.LocalDate;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class Ticket {

    @Min(value = 1, message = "PNR number must be positive.")
    private long pnrNo;

    @NotBlank(message = "Passenger name is required.")
    @Size(max = 100, message = "Passenger name cannot exceed 100 characters.")
    private String passengerName;

    @NotBlank(message = "Gender is required.")
    @Size(max = 50, message = "Gender cannot exceed 50 characters.")
    private String gender;

    @Min(value = 1, message = "Age must be at least 1.")
    private int age;

    @NotNull(message = "Journey date is required.")
    private LocalDate journeyDate;

    @NotBlank(message = "Seat number is required.")
    @Size(max = 20, message = "Seat number cannot exceed 20 characters.")
    private String seatNo;

    @Min(value = 1, message = "Booking ID must be positive.")
    private long bookingId;

    @NotBlank(message = "Ticket status is required.")
    @Size(max = 50, message = "Status cannot exceed 50 characters.")
    private String status;

    public Ticket() {
        super();
    }

    public Ticket(long pnrNo, String passengerName, String gender, int age,
                  LocalDate journeyDate, String seatNo, long bookingId, String status) {
        this.pnrNo = pnrNo;
        this.passengerName = passengerName;
        this.gender = gender;
        this.age = age;
        this.journeyDate = journeyDate;
        this.seatNo = seatNo;
        this.bookingId = bookingId;
        this.status = status;
    }

    public long getPnrNo() {
        return pnrNo;
    }

    public void setPnrNo(long pnrNo) {
        this.pnrNo = pnrNo;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public LocalDate getJourneyDate() {
        return journeyDate;
    }

    public void setJourneyDate(LocalDate journeyDate) {
        this.journeyDate = journeyDate;
    }

    public String getSeatNo() {
        return seatNo;
    }

    public void setSeatNo(String seatNo) {
        this.seatNo = seatNo;
    }

    public long getBookingId() {
        return bookingId;
    }

    public void setBookingId(long bookingId) {
        this.bookingId = bookingId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}