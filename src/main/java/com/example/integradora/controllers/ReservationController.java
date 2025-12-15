package com.example.integradora.controllers;

import com.example.integradora.services.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    @Autowired
    private ReservationService reservationService;

    // GET /api/reservations/book/{bookId}
    @GetMapping("/book/{bookId}")
    public ResponseEntity<?> getWaitlist(@PathVariable int bookId) {
        try {
            Map<String, Object> waitlist = reservationService.getWaitlistAsMap(bookId);
            return ResponseEntity.ok(waitlist);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE /api/reservations?userId={uid}&bookId={bid}
    @DeleteMapping
    public ResponseEntity<?> cancelReservation(
            @RequestParam int userId,
            @RequestParam int bookId) {
        try {
            String message = reservationService.cancelReservation(userId, bookId);
            return ResponseEntity.ok(Map.of("message", message));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
