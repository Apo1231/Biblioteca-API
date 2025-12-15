package com.example.integradora.services;

import com.example.integradora.models.Book;
import com.example.integradora.models.User;
import com.example.integradora.structures.ArrayQueue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ReservationService {

    @Autowired
    private BookService bookService;

    @Autowired
    private UserService userService;

    // GET /api/reservations/book/{bookId}
    public Map<String, Object> getWaitlistAsMap(int bookId) {
        Book book = bookService.findById(bookId);
        if (book == null) {
            throw new IllegalArgumentException("Libro no encontrado");
        }

        ArrayQueue<Integer> waitlist = book.getWaitlist();
        int size = waitlist.size();

        List<Map<String, Object>> waitlistData = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            int userId = waitlist.getAt(i);
            User user = userService.findById(userId);
            String userName = (user != null) ? user.getName() : "Desconocido";

            Map<String, Object> item = new HashMap<>();
            item.put("position", i + 1);
            item.put("userId", userId);
            item.put("userName", userName);

            waitlistData.add(item);
        }

        Map<String, Object> response = new HashMap<>();
        response.put("bookId", bookId);
        response.put("waitlist", waitlistData);

        return response;
    }

    // DELETE /api/reservations?userId={uid}&bookId={bid}
    public String cancelReservation(int userId, int bookId) {
        Book book = bookService.findById(bookId);
        if (book == null) {
            throw new IllegalArgumentException("Libro no encontrado");
        }

        ArrayQueue<Integer> q = book.getWaitlist();

        // Crear cola auxiliar con la capacidad original
        int originalCapacity = q.capacity();
        ArrayQueue<Integer> temp = new ArrayQueue<>(originalCapacity);

        boolean found = false;

        // Recorrer cola original
        while (!q.isEmpty()) {
            int current = q.dequeue();
            if (current != userId) {
                temp.enqueue(current);
            } else {
                found = true;
            }
        }

        if (!found) {
            throw new IllegalArgumentException("El usuario no esta en la lista de espera");
        }

        // Reemplazar cola original
        book.setWaitlist(temp);

        return "Reserva cancelada exitosamente.";
    }
}
