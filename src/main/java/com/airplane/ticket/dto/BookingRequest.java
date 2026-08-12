package com.airplane.ticket.dto;
import java.time.LocalDate;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class BookingRequest {

	    @NotNull(message = "Flight is required")
	    private Long flightId;

	    @NotNull(message = "Journey date is required")
	    @FutureOrPresent(message = "Journey date cannot be in the past")
	    private LocalDate journeyDate;

	    @NotNull(message = "Number of seats is required")
	    @Min(value = 1, message = "At least one seat is required")
	    private Integer seats;

	    public BookingRequest() {
	    }

	    public BookingRequest(Long flightId, LocalDate journeyDate, Integer seats) {
	        this.flightId = flightId;
	        this.journeyDate = journeyDate;
	        this.seats = seats;
	    }

	    public Long getFlightId() {
	        return flightId;
	    }

	    public void setFlightId(Long flightId) {
	        this.flightId = flightId;
	    }

	    public LocalDate getJourneyDate() {
	        return journeyDate;
	    }

	    public void setJourneyDate(LocalDate journeyDate) {
	        this.journeyDate = journeyDate;
	    }

	    public Integer getSeats() {
	        return seats;
	    }

	    public void setSeats(Integer seats) {
	        this.seats = seats;
	}
}
