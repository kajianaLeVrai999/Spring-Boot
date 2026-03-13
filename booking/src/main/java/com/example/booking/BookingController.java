package com.example.booking.controller;

import com.example.booking.model.Booking;
import com.example.booking.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/booking")
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }


    @GetMapping
    public List<Booking> getBookings() {
        return service.getBookings();
    }


    @PostMapping
    public ResponseEntity<?> createBooking(@RequestBody Booking booking) {


        if (booking.getRoomNumber() < 1 || booking.getRoomNumber() > 9) {
            return ResponseEntity
                    .badRequest()
                    .body("Room number must be between 1 and 9");
        }

        try {
            Booking newBooking = service.addBooking(booking);
            return ResponseEntity.ok(newBooking);
        }


        catch (RuntimeException e) {
            return ResponseEntity
                    .status(409)
                    .body("Room already reserved for this date");
        }
    }
}