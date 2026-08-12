package com.airplane.ticket.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class Passenger {

    @NotBlank(message = "Passenger name is required.")
    @Size(max = 100, message = "Passenger name cannot exceed 100 characters.")
    private String passengerName;

    @NotBlank(message = "Gender is required.")
    @Size(max = 50, message = "Gender cannot exceed 50 characters.")
    private String gender;

    @Min(value = 1, message = "Age must be at least 1.")
    @Max(value = 120, message = "Age cannot exceed 120.")
    private int age;

    public Passenger() {
        super();
    }

    public Passenger(String passengerName, String gender, int age) {
        this.passengerName = passengerName;
        this.gender = gender;
        this.age = age;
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
}