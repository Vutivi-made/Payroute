package com.payroute.payment_authorization_simulators.enums;

public enum DeclineReason {
    CARD_NOT_FOUND,
    MERCHANT_NOT_FOUND,
    CARD_BLOCKED,
    CARD_EXPIRED,
    INVALID_CVV,
    INSUFFICIENT_FUNDS,
    DAILY_LIMIT_EXCEEDED,
    FRAUD_SUSPECTED,
    INVALID_AMOUNT,
    INVALID_CURRENCY,
    SYSTEM_ERROR
}
