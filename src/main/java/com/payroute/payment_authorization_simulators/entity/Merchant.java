package com.payroute.payment_authorization_simulators.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "merchants")
public class Merchant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String merchantName;

    @Column(nullable = false)
    private String category;

    @Column(nullable = false)
    private String country;

    @Column(nullable = false, unique = true)
    private String merchantCode;

    @OneToMany(mappedBy = "merchant", cascade = CascadeType.ALL)
    private List<Transaction> transactions = new ArrayList<>();

    // Required by JPA
    public Merchant() {
    }

    public Merchant(Long id,
                    String merchantName,
                    String category,
                    String country,
                    String merchantCode) {

        this.id = id;
        this.merchantName = merchantName;
        this.category = category;
        this.country = country;
        this.merchantCode = merchantCode;
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
        transaction.setMerchant(this);
    }

    // Getters and Setters

    public String getMerchantCode() {
        return merchantCode;
    }

    public void setMerchantCode(String merchantCode) {
        this.merchantCode = merchantCode;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getMerchantName() {
        return merchantName;
    }

    public void setMerchantName(String merchantName) {
        this.merchantName = merchantName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
    }
}