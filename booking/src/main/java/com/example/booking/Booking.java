package com.example.booking.model;

import java.time.LocalDate;

public class Booking {

    private int roomNumber;
    private String customerName;
    private LocalDate date;

    public Booking() {}

    public Booking(int roomNumber, String customerName, LocalDate date) {
        this.roomNumber = roomNumber;
        this.customerName = customerName;
        this.date = date;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}