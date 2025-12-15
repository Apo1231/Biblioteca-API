package com.example.integradora.dto;

public class BookCreateRequest {
    private String title;
    private String author;
    private String category;
    private int totalCopies;
    //En el proyecto solo necesito BookCreateRequest copmo dto porque es
    // el único caso donde excluyo campos del modelo, es deicr el cliente no debe
    // enviar availableCopies ni id, son cosas que se asignan mediante el programa

    public BookCreateRequest() { }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public int getTotalCopies() { return totalCopies; }
    public void setTotalCopies(int totalCopies) { this.totalCopies = totalCopies; }
}
