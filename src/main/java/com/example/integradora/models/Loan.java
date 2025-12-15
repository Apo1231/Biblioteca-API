package com.example.integradora.models;

public class Loan {
    //prestamo
    private Integer id;
    private Integer userId;
    private Integer bookId;

    // Según sea el caso "ACTIVE","RETURNED"
    private String status;


//    private String loanDate;   // puede ser String (ej. ISO 8601) —> opcional
//
//    private String returnDate; // null si no se ha devuelto —> opcional
//decidi no agregarlos dado que son opcionales

//mas vale tenerlo y no ocuparlo que ocuparlo y no tenerlo
    public Loan() { }

    public Loan(Integer id, Integer userId, Integer bookId, String status, String loanDate, String returnDate) {
        this.id = id;
        this.userId = userId;
        this.bookId = bookId;
        this.status = status;

    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public Integer getBookId() { return bookId; }
    public void setBookId(Integer bookId) { this.bookId = bookId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    @Override
    public String toString() {
        return "Loan{id=" + id +
                ", userId=" + userId +
                ", bookId=" + bookId +
                ", status='" + status + '\'' +
                '}';
    }
}
