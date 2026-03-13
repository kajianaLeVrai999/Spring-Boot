package com.example.booking.service;

import com.example.booking.model.Booking;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookingService {

    private final List<Booking> bookings = new ArrayList<>();

    public List<Booking> getBookings() {
        return bookings;
    }

    public Booking addBooking(Booking booking) {


        for (Booking b : bookings) {
            if (b.getRoomNumber() == booking.getRoomNumber()
                    && b.getDate().equals(booking.getDate())) {
                throw new RuntimeException("Room already booked");
            }
        }

        bookings.add(booking);
        return booking;
    }
}