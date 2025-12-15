package com.example.integradora.controllers;

import com.example.integradora.dto.BookCreateRequest;
import com.example.integradora.models.Book;
import com.example.integradora.services.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
//todo lo relacionado a libros
public class BookController {

    @Autowired
    private BookService bookService;

    // POST /api/books
    @PostMapping
    //aqui abajo con request body convertimos el texto en json a parametros de un objeto
    public ResponseEntity<Book> createBook(@RequestBody BookCreateRequest request) {
        try {
            Book book = bookService.createBook(
                request.getTitle(),
                request.getAuthor(),
                request.getCategory(),
                request.getTotalCopies()
            );
            return ResponseEntity.status(HttpStatus.CREATED).body(book);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // GET /api/books
    @GetMapping
    public ResponseEntity<Book[]> getAllBooks() {
        Book[] books = bookService.getAllBooks();
        return ResponseEntity.ok(books);
    }

    // GET /api/books/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable int id) {
        Book book = bookService.findById(id);
        if (book == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(book);
    }

    // GET /api/books/search?title=...&author=...&category=...
    @GetMapping("/search")
    public ResponseEntity<Book[]> searchBooks(
            //se hacen no necesarios para que no trruene si nop se dan
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author,
            @RequestParam(required = false) String category) {
        Book[] books = bookService.search(title, author, category);
        return ResponseEntity.ok(books);
    }

    // PUT /api/books/{id}/status
    @PutMapping("/{id}/status")
    public ResponseEntity<Book> changeStatus(@PathVariable int id, @RequestParam boolean active) {
        try {
            Book book = bookService.changeStatus(id, active);
            return ResponseEntity.ok(book);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
