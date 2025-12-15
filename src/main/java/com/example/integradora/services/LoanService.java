package com.example.integradora.services;

import com.example.integradora.models.Book;
import com.example.integradora.models.Loan;
import com.example.integradora.models.User;
import com.example.integradora.models.HistoryAction;
import com.example.integradora.structures.SinglyLinkedList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class LoanService {

    private SinglyLinkedList<Loan> loans = new SinglyLinkedList<>();
    private int nextId = 1;

    @Autowired
    private BookService bookService;

    @Autowired
    private UserService userService;

    @Autowired
    private HistoryService historyService;

    // POST /api/loans (FLUJO COMPLETO: CASO A y CASO B)
    public Object createLoan(int userId, int bookId) {
        // 1) Validar usuario y libro
        User user = userService.findById(userId);
        if (user == null) {
            throw new IllegalArgumentException("Usuario no encontrado");
        }

        Book book = bookService.findById(bookId);
        if (book == null) {
            throw new IllegalArgumentException("Libro no encontrado");
        }

        // 2) Validar que el libro esté activo
        if (!book.isActive()) {
            throw new IllegalArgumentException("Libro inactivo");
        }

        // 3) Revisar availableCopies
        if (book.getAvailableCopies() > 0) {
            // CASO A: Crear préstamo (CREATE_LOAN)
            
            // 3.1) Crear nuevo Loan
            String loanDate = LocalDateTime.now().toString();
            Loan loan = new Loan(nextId++, userId, bookId, "ACTIVE", loanDate, null);

            // 3.2) Guardar préstamo
            loans.addLast(loan);

            // 3.3) Guardar valor previo de availableCopies
            int prev = book.getAvailableCopies();

            // 3.4) Decrementar
            book.setAvailableCopies(prev - 1);

            // 3.5) Crear HistoryAction
            HistoryAction h = new HistoryAction();
            h.setActionType("CREATE_LOAN");
            //lo que se menciona en enums, use string para simplicidad
            h.setUserId(userId);
            h.setBookId(bookId);
            h.setLoanId(loan.getId());
            h.setPreviousAvailableCopies(prev);

            historyService.push(h);

            // 3.6) Responder con 201 y el Loan
            return loan;

        } else {
            // CASO B: Agregar a lista de espera (ADD_TO_WAITLIST)

            // 3.1) Tomar cola de espera
            book.getWaitlist().enqueue(userId);

            // 3.2) Crear HistoryAction
            HistoryAction h = new HistoryAction();
            h.setActionType("ADD_TO_WAITLIST");
            h.setUserId(userId);
            h.setBookId(bookId);

            historyService.push(h);

            // 3.3) Responder mensaje
            return new WaitlistResponse("No hay copias disponibles, Has sido agregado a la lista de espera.");
        }
    }

    // POST /api/loans/{loanId}/return (FLUJO COMPLETO DEVOLUCIÓN)
    public String returnLoan(int loanId) {
        // 1) Buscar Loan
        Loan loan = loans.findFirst(l -> l.getId() == loanId);
        if (loan == null) {
            throw new IllegalArgumentException("Prestamo no encontrado");
        }

        if ("RETURNED".equals(loan.getStatus())) {
            throw new IllegalArgumentException("Prestamo previamente devuelto");
        }

        // 2) Marcar como devuelto
        loan.setStatus("RETURNED");
        // 3) Buscar Book
        Book book = bookService.findById(loan.getBookId());

        // 4) Revisar waitlist
        if (!book.getWaitlist().isEmpty()) {
            // CASO A: waitlist NO vacía

            // 4.1) Obtener siguiente usuario
            int nextUserId = book.getWaitlist().dequeue();

            // 4.2) Crear nuevo Loan
            String loanDate = LocalDateTime.now().toString();
            Loan newLoan = new Loan(nextId++, nextUserId, book.getId(), "ACTIVE", loanDate, null);

            // 4.3) Agregar newLoan
            loans.addLast(newLoan);

            // 4.4) NO modificar availableCopies

            // 4.5) No registrar en historial

            return "Libro devuelto. Usuario " + nextUserId + " recibió el préstamo automáticamente.";

        } else {
            // CASO B: waitlist vacía

            // 4.1) Incrementar copias disponibles
            book.setAvailableCopies(book.getAvailableCopies() + 1);

            // 4.2) No registrar en historial

            return "Libro devuelto. Copia ya disponible.";
        }
    }

    // GET /api/loans/active
    public Loan[] getActiveLoans() {
        Object[] all = loans.toArray();
        SinglyLinkedList<Loan> actives = new SinglyLinkedList<>();

        for (Object obj : all) {
            Loan l = (Loan) obj;
            if ("ACTIVE".equals(l.getStatus())) {
                actives.addLast(l);
            }
        }

        Object[] raw = actives.toArray();
        Loan[] result = new Loan[raw.length];
        for (int i = 0; i < raw.length; i++) {
            result[i] = (Loan) raw[i];
        }
        return result;
    }

    // GET /api/loans/user/{userId}
    public Loan[] getLoansByUser(int userId) {
        Object[] all = loans.toArray();
        SinglyLinkedList<Loan> userLoans = new SinglyLinkedList<>();

        for (Object obj : all) {
            Loan l = (Loan) obj;
            if (l.getUserId() == userId) {
                userLoans.addLast(l);
            }
        }

        Object[] raw = userLoans.toArray();
        Loan[] result = new Loan[raw.length];
        for (int i = 0; i < raw.length; i++) {
            result[i] = (Loan) raw[i];
        }
        return result;
    }

    // Método auxiliar interno (para UndoService)

    public void removeLoan(int loanId) {
        loans.removeFirstMatch(l -> l.getId() == loanId);
    }

    // Clase auxiliar para respuesta JSON de waitlist
    public static class WaitlistResponse {
        private String message;

        public WaitlistResponse(String message) {
            this.message = message;
        }

        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
    }
}
