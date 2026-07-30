package com.payroute.payment_authorization_simulators.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "banks")
public class Bank {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String bankName;

    @Column(nullable = false, unique = true)
    private String bankCode;

    @Column(nullable = false)
    private String country;

    @OneToMany(mappedBy = "bank", cascade = CascadeType.ALL)
    private List<Card> cards = new ArrayList<>();

    public Bank() {
    }

    public Bank(Long id, String bankName,
                String bankCode, String country) {

        this.id = id;
        this.bankName = bankName;
        this.bankCode = bankCode;
        this.country = country;
    }

    public void addCard(Card card) {
        cards.add(card);
        card.setBank(this);      // Keep both sides of the relationship in sync
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getBankCode() {
        return bankCode;
    }

    public void setBankCode(String bankCode) {
        this.bankCode = bankCode;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public List<Card> getCards() {
        return cards;
    }

    public void setCards(List<Card> cards) {
        this.cards = cards;
    }
}