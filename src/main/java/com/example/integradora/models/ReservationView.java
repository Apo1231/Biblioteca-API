package com.example.integradora.models;

public class ReservationView {
    //aunque era opcional haacerlo, decidi integrarla para practicidad al momento de su uso y por si las moscas
    private Integer position;
    private Integer userId;
    private String userName;

    public ReservationView() { }

    public ReservationView(Integer position, Integer userId, String userName) {
        this.position = position;
        this.userId = userId;
        this.userName = userName;
    }

    public int getPosition() { return position; }
    public void setPosition(Integer position) { this.position = position; }

    public int getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
}
