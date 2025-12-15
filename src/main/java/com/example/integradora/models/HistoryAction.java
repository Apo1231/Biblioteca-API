package com.example.integradora.models;

public class HistoryAction {

    private String actionType;  // "CREATE_LOAN" o "ADD_TO_WAITLIST"
    private Integer userId;
    private Integer bookId;
    private Integer loanId;             // solo para CREATE_LOAN
    private Integer previousAvailableCopies; // solo para CREATE_LOAN
    private String timestamp;           // opcional

    public HistoryAction() { }

    public HistoryAction(String actionType, Integer userId, Integer bookId,
                         Integer loanId, Integer previousAvailableCopies, String timestamp) {
        this.actionType = actionType;
        this.userId = userId;
        this.bookId = bookId;
        this.loanId = loanId;
        this.previousAvailableCopies = previousAvailableCopies;
        this.timestamp = timestamp;
    }
    // constructor, getters, setters...

    public String getActionType() { return actionType; }
    public void setActionType(String actionType) { this.actionType = actionType; }

    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public Integer getBookId() { return bookId; }
    public void setBookId(Integer bookId) { this.bookId = bookId; }

    public Integer getLoanId() { return loanId; }
    public void setLoanId(Integer loanId) { this.loanId = loanId; }

    public Integer getPreviousAvailableCopies() {
        return previousAvailableCopies; }
    public void setPreviousAvailableCopies(Integer previousAvailableCopies) {
        this.previousAvailableCopies = previousAvailableCopies;
    }
    @Override
    public String toString() {
        return "HistoryAction{" +
                "actionType='" + actionType + '\'' +
                ", userId=" + userId +
                ", bookId=" + bookId +
                ", loanId=" + loanId +
                ", previousAvailableCopies=" + previousAvailableCopies +
                ", timestamp='" + timestamp + '\'' +
                '}';
    }
}
