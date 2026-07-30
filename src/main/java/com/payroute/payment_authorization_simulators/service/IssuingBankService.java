package com.payroute.payment_authorization_simulators.service;

import com.payroute.payment_authorization_simulators.dto.BankAuthorizationResponse;
import com.payroute.payment_authorization_simulators.entity.Card;
import com.payroute.payment_authorization_simulators.enums.DeclineReason;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
public class IssuingBankService {

    public BankAuthorizationResponse authorize(Card card, BigDecimal amount) {
        if (card.getBalance().compareTo(amount) < 0) {
            return new BankAuthorizationResponse(
                    false,
                    null,
                    DeclineReason.INSUFFICIENT_FUNDS
            );
        }
        return new BankAuthorizationResponse(
                true,
                generateAuthorizationCode(),
                null
        );
    }

    private String generateAuthorizationCode() {
        return UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 8)
                .toUpperCase();
    }
}
