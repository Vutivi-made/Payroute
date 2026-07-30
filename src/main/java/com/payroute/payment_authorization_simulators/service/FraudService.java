package com.payroute.payment_authorization_simulators.service;

import com.payroute.payment_authorization_simulators.dto.PaymentRequest;
import com.payroute.payment_authorization_simulators.entity.Card;
import com.payroute.payment_authorization_simulators.entity.Merchant;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class FraudService {


    public boolean isFraudulent(Card card,
                                Merchant merchant,
                                PaymentRequest request) {


        if (isHighAmount(request)) {
            return true;
        }


        if (isHighRiskMerchant(merchant)) {
            return true;
        }


        return false;
    }


    private boolean isHighAmount(PaymentRequest request) {

        BigDecimal fraudThreshold = new BigDecimal("10000");

        return request.getAmount()
                .compareTo(fraudThreshold) > 0;
    }


    private boolean isHighRiskMerchant(Merchant merchant) {

        return merchant.getCategory()
                .equalsIgnoreCase("GAMBLING");

    }
}