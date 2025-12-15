package com.example.integradora.controllers;

import com.example.integradora.models.Loan;
import com.example.integradora.services.LoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    @Autowired
    private LoanService loanService;

    // POST /api/loans
    @PostMapping
    public ResponseEntity<?> createLoan(@RequestBody Map<String, Integer> request) {
        try {
            int userId = request.get("userId");
            int bookId = request.get("bookId");
            Object result = loanService.createLoan(userId, bookId);

            //Un objeto Loan (CASO A: se creó el préstamo)
            if (result instanceof Loan) {
                return ResponseEntity.status(HttpStatus.CREATED).body(result);
            }
            //Un objeto WaitlistResponse (CASO B: se agregó a waitlist)
            else {
                return ResponseEntity.ok(result);
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // POST /api/loans/{loanId}/return
    @PostMapping("/{loanId}/return")
    public ResponseEntity<?> returnLoan(@PathVariable int loanId) {
        try {
            String message = loanService.returnLoan(loanId);
            return ResponseEntity.ok(Map.of("message", message));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // GET /api/loans/active
    @GetMapping("/active")
    public ResponseEntity<Loan[]> getActiveLoans() {
        Loan[] loans = loanService.getActiveLoans();
        return ResponseEntity.ok(loans);
    }

    // GET /api/loans/user/{userId}
    @GetMapping("/user/{userId}")
    public ResponseEntity<Loan[]> getLoansByUser(@PathVariable int userId) {
        Loan[] loans = loanService.getLoansByUser(userId);
        return ResponseEntity.ok(loans);
    }
}
