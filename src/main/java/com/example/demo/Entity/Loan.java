package com.example.demo.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name="loan")
public class Loan {

    public Loan() {
        this.rateofinterest=10.0;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long lid;

    private double amount;

    private String status;

    private final double rateofinterest;

    public Long getLid() {
        return lid;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getStatus() {
        return status;
    }

    public void setstatus(String status) {
        this.status = status;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Loan(double amount, String status) {
        this.amount = amount;
        this.status = status;
        this.rateofinterest = 10.0;
    }

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;

}