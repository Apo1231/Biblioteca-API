package com.example.integradora.services;

import com.example.integradora.models.Book;
import com.example.integradora.structures.SinglyLinkedList;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    private SinglyLinkedList<Book> books = new SinglyLinkedList<>();
    private int nextId = 1;

    // POST /api/books
    public Book createBook(String title, String author, String category, int totalCopies) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("No puede estar vacio el campo titulo");
        }
        if (totalCopies < 0) {
            throw new IllegalArgumentException("Numero de copias no puede ser negativo");
        }

        // regla, availableCopies = totalCopies al crear
        Book book = new Book(nextId++, title, author, category, totalCopies);
        books.addLast(book);
        return book;
    }

    // GET /api/books
    public Book[] getAllBooks() {
        Object[] raw = books.toArray();
        Book[] result = new Book[raw.length];
        for (int i = 0; i < raw.length; i++) {
            result[i] = (Book) raw[i];
        }
        return result;
    }

    // GET /api/books/{id}
    public Book findById(int id) {
        //traduccion de la lambda seria, busca el primer libro b tal que su ID sea igual al id que busco
        return books.findFirst(b -> b.getId() == id);
    }

    // GET /api/books/search?...
    public Book[] search(String title, String author, String category) {
        Object[] all = books.toArray();
        SinglyLinkedList<Book> filtered = new SinglyLinkedList<>();

        for (Object obj : all) {
            //se hace el casteo de obj a Book para que sea legible para la compu
            //caso contrario entra como Object dado que asi
            // indica el metodo toArray, mas no como tipo Book
            Book b = (Book) obj;
            //bandera o semaforo, empieza en true y se redefine en cada if
            boolean match = true;

            if (title != null && !title.trim().isEmpty()) {
                if (!b.getTitle().toLowerCase().contains(title.toLowerCase())) {
                    match = false;
                }
            }

            if (author != null && !author.trim().isEmpty()) {
                if (!b.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                    match = false;
                }
            }

            if (category != null && !category.trim().isEmpty()) {
                if (!b.getCategory().toLowerCase().contains(category.toLowerCase())) {
                    match = false;
                }
            }

            if (match) {
                filtered.addLast(b);
            }
        }

        Object[] rawFiltered = filtered.toArray();
        Book[] result = new Book[rawFiltered.length];
        for (int i = 0; i < rawFiltered.length; i++) {
            result[i] = (Book) rawFiltered[i];
        }
        return result;
    }

    // PUT /api/books/{id}/status (cambio de estado active)
    public Book changeStatus(int id, boolean active) {
        Book book = findById(id);
        if (book == null) {
            throw new IllegalArgumentException("Libro no encontrado");
        }
        book.setActive(active);
        return book;
    }
}