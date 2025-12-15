package com.example.integradora.models;

import com.example.integradora.structures.ArrayQueue;

public class Book {
//    Notas:
//
//            - totalCopies: número total de copias físicas del libro.
//
//- availableCopies: cuántas copias están libres para prestar.
//
//            - active: si el libro está disponible o dado de baja lógica.
//
//            - waitlist: cola (ArrayQueue<Integer>) que guarda los userId de usuarios en lista de espera.

    private Integer id;
    private String title;
    private String author;
    private String category;

    private Integer totalCopies;
    private Integer availableCopies;
    private boolean active;
    private ArrayQueue<Integer> waitlist;

    public Book() {
        this.active = true;
        this.waitlist = new ArrayQueue<>(10); // 10 porque como dicen, sin tanta crema porque se aguada la tostada
    }

    // Constructor recomendado para CREAR libros (availableCopies se calcula)
    public Book(Integer id, String title, String author, String category, Integer totalCopies) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.category = category;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies; // por obviedad, las disponibles comienzan siendo equivalentes en cantidad a las declardas como num total

        this.active = true;
        this.waitlist = new ArrayQueue<>(10);
    }
    //todos los getters y setters se ocupen o no
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public int getTotalCopies() { return totalCopies; }
    public void setTotalCopies(Integer totalCopies) { this.totalCopies = totalCopies; }

    public int getAvailableCopies() { return availableCopies; }
    public void setAvailableCopies(Integer availableCopies) { this.availableCopies = availableCopies; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public ArrayQueue<Integer> getWaitlist() { return waitlist; }
    public void setWaitlist(ArrayQueue<Integer> waitlist) { this.waitlist = waitlist; }

    //para que sean legibles en su momento
    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", category='" + category + '\'' +
                ", totalCopies=" + totalCopies +
                ", availableCopies=" + availableCopies +
                ", active=" + active +
                ", waitlist=" + waitlist +
                '}';
    }
}
