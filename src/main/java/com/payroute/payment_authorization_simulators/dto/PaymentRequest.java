package com.payroute.payment_authorization_simulators.dto;

import java.math.BigDecimal;

public class PaymentRequest {

    private String cardNumber;
    private int expiryMonth;
    private int expiryYear;
    private String cvv;

    private BigDecimal amount;
    private String currency;

    private String merchantCode;

    // Constructor

    public PaymentRequest(String cardNumber, String merchantCode, String currency, BigDecimal amount, String cvv, int expiryYear, int expiryMonth) {
        this.cardNumber = cardNumber;
        this.merchantCode = merchantCode;
        this.currency = currency;
        this.amount = amount;
        this.cvv = cvv;
        this.expiryYear = expiryYear;
        this.expiryMonth = expiryMonth;
    }

    // Empty constructor
    public PaymentRequest(){}
    // Getters & Setters

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getMerchantCode() {
        return merchantCode;
    }

    public void setMerchantCode(String merchantCode) {
        this.merchantCode = merchantCode;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getCvv() {
        return cvv;
    }

    public void setCvv(String cvv) {
        this.cvv = cvv;
    }

    public int getExpiryYear() {
        return expiryYear;
    }

    public void setExpiryYear(int expiryYear) {
        this.expiryYear = expiryYear;
    }

    public int getExpiryMonth() {
        return expiryMonth;
    }

    public void setExpiryMonth(int expiryMonth) {
        this.expiryMonth = expiryMonth;
    }
}