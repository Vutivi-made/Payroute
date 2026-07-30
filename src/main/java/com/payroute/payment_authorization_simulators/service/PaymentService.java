package com.payroute.payment_authorization_simulators.service;

import com.payroute.payment_authorization_simulators.dto.BankAuthorizationResponse;
import com.payroute.payment_authorization_simulators.dto.PaymentRequest;
import com.payroute.payment_authorization_simulators.dto.PaymentResponse;
import com.payroute.payment_authorization_simulators.entity.Card;
import com.payroute.payment_authorization_simulators.entity.Merchant;
import com.payroute.payment_authorization_simulators.entity.Transaction;
import com.payroute.payment_authorization_simulators.enums.CardStatus;
import com.payroute.payment_authorization_simulators.enums.DeclineReason;
import com.payroute.payment_authorization_simulators.enums.TransactionStatus;
import com.payroute.payment_authorization_simulators.repository.CardRepo;
import com.payroute.payment_authorization_simulators.repository.MerchantRepo;
import com.payroute.payment_authorization_simulators.repository.TransactionRepo;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.YearMonth;

@Service
public class PaymentService {
    private final CardRepo cardRepository;
    private final MerchantRepo merchantRepository;
    private final TransactionRepo transactionRepository;

    private final FraudService fraudService;
    private final IssuingBankService issuingBankService;
    public PaymentService(CardRepo cardRepository, MerchantRepo merchantRepository, TransactionRepo transactionRepository, FraudService fraudService, IssuingBankService issuingBankService) {
        this.cardRepository = cardRepository;
        this.merchantRepository = merchantRepository;
        this.transactionRepository = transactionRepository;
        this.fraudService = fraudService;
        this.issuingBankService = issuingBankService;
    }
    public PaymentResponse authorizePayment(PaymentRequest request) {

        Card card = findCard(request.getCardNumber());

        if (card == null) {
            return new PaymentResponse(
                    false,
                    null,
                    "Payment Declined",
                    DeclineReason.CARD_NOT_FOUND
            );
        }


        Merchant merchant = findMerchant(request.getMerchantCode());

        if (merchant == null) {
            return new PaymentResponse(
                    false,
                    null,
                    "Payment Declined",
                    DeclineReason.MERCHANT_NOT_FOUND
            );
        }

        if (!isCardActive(card)) {

            return new PaymentResponse(
                    false,
                    null,
                    "Payment Declined",
                    DeclineReason.CARD_BLOCKED
            );

        }


        if (isCardExpired(card)) {

            return new PaymentResponse(
                    false,
                    null,
                    "Payment Declined",
                    DeclineReason.CARD_EXPIRED
            );

        }


        if (!isCvvValid(card, request.getCvv())) {

            return new PaymentResponse(
                    false,
                    null,
                    "Payment Declined",
                    DeclineReason.INVALID_CVV
            );

        }



        if (fraudService.isFraudulent(card, merchant, request)) {

            return new PaymentResponse(
                    false,
                    null,
                    "Payment Declined",
                    DeclineReason.FRAUD_SUSPECTED
            );

        }



        BankAuthorizationResponse bankResponse =
                issuingBankService.authorize(
                        card,
                        request.getAmount()
                );



        if (!bankResponse.isApproved()) {

            Transaction declinedTransaction = createTransaction(card, merchant, request, TransactionStatus.DECLINED, bankResponse.getDeclineReason(), null);

            transactionRepository.save(declinedTransaction);


            return new PaymentResponse(
                    false,
                    null,
                    "Payment Declined",
                    bankResponse.getDeclineReason()
            );
        }



        Transaction approvedTransaction = createTransaction(
                card,
                merchant,
                request,
                TransactionStatus.APPROVED,
                null,
                bankResponse.getAuthorizationCode()
        );


        transactionRepository.save(approvedTransaction);

        return new PaymentResponse(
                true,
                approvedTransaction.getAuthorizationCode(),
                "Payment Approved",
                null
        );
    }
    private Card findCard(String cardNumber) {

        return cardRepository.findByCardNumber(cardNumber).orElse(null);

    }
    private Merchant findMerchant(String merchantCode) {

        return merchantRepository.findByMerchantCode(merchantCode)
                .orElse(null);

    }

    private boolean isCardActive(Card card) {
        return card.getStatus()== CardStatus.ACTIVE;

    }
    private boolean isCardExpired(Card card) {

        YearMonth expiry =
                YearMonth.of(card.getExpiryYear(), card.getExpiryMonth());

        return expiry.isBefore(YearMonth.now());

    }
    private boolean isCvvValid(Card card, String cvv) {

        return card.getCvv().equalsIgnoreCase(cvv);

    }

    private Transaction createTransaction(Card card,
                                          Merchant merchant,
                                          PaymentRequest request,
                                          TransactionStatus status,
                                          DeclineReason declineReason,
                                          String authorizationCode) {

        Transaction transaction = new Transaction();

        transaction.setCard(card);
        transaction.setMerchant(merchant);

        transaction.setAmount(request.getAmount());
        transaction.setCurrency(request.getCurrency());

        transaction.setTimestamp(LocalDateTime.now());

        transaction.setStatus(status);

        transaction.setDeclineReason(declineReason);

        transaction.setAuthorizationCode(authorizationCode);

        return transaction;
    }
}
