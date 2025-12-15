package com.example.integradora.services;

import com.example.integradora.models.Book;
import com.example.integradora.models.HistoryAction;
import com.example.integradora.structures.ArrayQueue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UndoService {

    @Autowired
    private HistoryService historyService;

    @Autowired
    private BookService bookService;

    @Autowired
    private LoanService loanService;

    // POST /api/history/undo
    public String undo() {
        // 1) Verificar si el stack ta vacío, si es asi no no hace nada
        if (historyService.isEmpty()) {
            throw new IllegalStateException("No hay acciones para deshacer");
        }

        // 2) Obtener última accion para ver que se hara, se guarda en h como obketo
        HistoryAction h = historyService.pop();

        // 3) Revisar tipo de acción y actuar en base a lo recibido
        if ("CREATE_LOAN".equals(h.getActionType())) {
            return undoCreateLoan(h);
        } else if ("ADD_TO_WAITLIST".equals(h.getActionType())) {
            return undoAddToWaitlist(h);
        } else {
                throw new IllegalStateException("Accion desconocida");
        }
    }

    // CASO 1: UNDO de CREATE_LOAN
    private String undoCreateLoan(HistoryAction h) {
        // 1) Buscar y eliminar el Loan
        loanService.removeLoan(h.getLoanId());

        // 2) Buscar Book
        Book book = bookService.findById(h.getBookId());
        if (book == null) {
            throw new IllegalArgumentException("Libro no encontrado");
        }

        // 3) Restaurar availableCopies al valor anterior
        book.setAvailableCopies(h.getPreviousAvailableCopies());

        // 4) Responder y finalizar
        return "Se deshizo la creación del préstamo. La copia volvió a estar disponible.";
    }

    // CASO 2: UNDO de ADD_TO_WAITLIST
    private String undoAddToWaitlist(HistoryAction h) {
        // 1) Obtener bookId y userId
        int bookId = h.getBookId();
        int userId = h.getUserId();

        // 2) Buscar Book
        Book book = bookService.findById(bookId);
        if (book == null) {
            throw new IllegalArgumentException("Libro no encontrado");
        }

        // 3) Tomar
        //se instancia la lista de espera en un objeto temporal de aqui, que sera q
        ArrayQueue<Integer> q = book.getWaitlist();
        int originalCapacity = q.capacity();
        ArrayQueue<Integer> temp = new ArrayQueue<>(originalCapacity);

        // 4) Recorrer cola original ya copiada
        while (!q.isEmpty()) {
            int current = q.dequeue();
            if (current != userId) {
                temp.enqueue(current);
            }
        }

        // 5) Reemplazar cola original
        book.setWaitlist(temp);

        // 6) Responder
        return "Se deshizo la reservacion del usuario en la lista de espera";
    }
}
