package com.payroute.payment_authorization_simulators.service;

import com.payroute.payment_authorization_simulators.dto.BankAuthorizationResponse;
import com.payroute.payment_authorization_simulators.dto.PaymentRequest;
import com.payroute.payment_authorization_simulators.entity.Card;
import com.payroute.payment_authorization_simulators.entity.Merchant;

public class BankRouterService {
    public interface IssuingBank {

        BankAuthorizationResponse authorize(
                Card card,
                Merchant merchant,
                PaymentRequest request
        );

    }
}
