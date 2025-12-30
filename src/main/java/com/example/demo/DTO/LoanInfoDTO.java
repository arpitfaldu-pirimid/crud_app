package com.example.demo.DTO;

public class LoanInfoDTO {

    private Long loanId;
    private String userName;
    private String userEmail;
    private double amount;
    private String status;

    public LoanInfoDTO(Long loanId, String userName, String userEmail,
                           double amount, String status) {
        this.loanId = loanId;
        this.userName = userName;
        this.userEmail = userEmail;
        this.amount = amount;
        this.status = status;
    }

    public Long getLoanId() {
        return loanId;
    }

    public String getUserName() {
        return userName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public double getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }
}
