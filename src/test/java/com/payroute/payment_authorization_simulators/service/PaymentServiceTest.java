package com.payroute.payment_authorization_simulators.service;

import com.payroute.payment_authorization_simulators.dto.BankAuthorizationResponse;
import com.payroute.payment_authorization_simulators.dto.PaymentRequest;
import com.payroute.payment_authorization_simulators.dto.PaymentResponse;
import com.payroute.payment_authorization_simulators.entity.Card;
import com.payroute.payment_authorization_simulators.entity.Merchant;
import com.payroute.payment_authorization_simulators.entity.Transaction;
import com.payroute.payment_authorization_simulators.enums.CardStatus;
import com.payroute.payment_authorization_simulators.enums.DeclineReason;
import com.payroute.payment_authorization_simulators.repository.CardRepo;
import com.payroute.payment_authorization_simulators.repository.MerchantRepo;
import com.payroute.payment_authorization_simulators.repository.TransactionRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.Optional;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PaymentServiceTest {

    @Mock
    private CardRepo cardRepo;

    @Mock
    private MerchantRepo merchantRepo;

    @Mock
    private TransactionRepo transactionRepo;

    @Mock
    private FraudService fraudService;

    @Mock
    private IssuingBankService issuingBankService;

    @InjectMocks
    private PaymentService paymentService;

    private Card card;
    private Merchant merchant;
    private PaymentRequest request;

    @BeforeEach
    void setUp() {

        card = new Card();
        card.setCardNumber("4111111111111111");
        card.setCvv("123");
        card.setStatus(CardStatus.ACTIVE);
        card.setExpiryMonth(12);
        card.setExpiryYear(YearMonth.now().plusYears(2).getYear());
        card.setBalance(new BigDecimal("5000"));

        merchant = new Merchant();
        merchant.setMerchantCode("SHOP001");
        merchant.setCategory("RETAIL");

        request = new PaymentRequest();
        request.setCardNumber("4111111111111111");
        request.setMerchantCode("SHOP001");
        request.setCvv("123");
        request.setAmount(new BigDecimal("250"));
        request.setCurrency("ZAR");
    }

    @Test
    void shouldApprovePayment() {

        when(cardRepo.findByCardNumber(anyString()))
                .thenReturn(Optional.of(card));

        when(merchantRepo.findByMerchantCode(anyString()))
                .thenReturn(Optional.of(merchant));

        when(fraudService.isFraudulent(any(), any(), any()))
                .thenReturn(false);

        when(issuingBankService.authorize(any(), any()))
                .thenReturn(
                        new BankAuthorizationResponse(
                                true,
                                "ABC12345",
                                null
                        )
                );

        PaymentResponse response =
                paymentService.authorizePayment(request);

        assertTrue(response.isApproved());

        assertEquals(
                "Payment Approved",
                response.getMessage()
        );

        assertEquals(
                "ABC12345",
                response.getAuthorizationCode()
        );

        verify(transactionRepo, times(1))
                .save(any(Transaction.class));
    }

    @Test
    void shouldRejectCardNotFound() {

        when(cardRepo.findByCardNumber(anyString()))
                .thenReturn(Optional.empty());

        PaymentResponse response =
                paymentService.authorizePayment(request);

        assertFalse(response.isApproved());

        assertEquals(
                DeclineReason.CARD_NOT_FOUND,
                response.getDeclineReason()
        );

        verify(transactionRepo, never())
                .save(any());
    }

    @Test
    void shouldRejectInvalidCvv() {

        card.setCvv("999");

        when(cardRepo.findByCardNumber(anyString()))
                .thenReturn(Optional.of(card));

        when(merchantRepo.findByMerchantCode(anyString()))
                .thenReturn(Optional.of(merchant));

        PaymentResponse response =
                paymentService.authorizePayment(request);

        assertFalse(response.isApproved());

        assertEquals(
                DeclineReason.INVALID_CVV,
                response.getDeclineReason()
        );

        verify(transactionRepo, never())
                .save(any());
    }

    @Test
    void shouldRejectFraudulentTransaction() {

        when(cardRepo.findByCardNumber(anyString()))
                .thenReturn(Optional.of(card));

        when(merchantRepo.findByMerchantCode(anyString()))
                .thenReturn(Optional.of(merchant));

        when(fraudService.isFraudulent(any(), any(), any()))
                .thenReturn(true);

        PaymentResponse response =
                paymentService.authorizePayment(request);

        assertFalse(response.isApproved());

        assertEquals(
                DeclineReason.FRAUD_SUSPECTED,
                response.getDeclineReason()
        );

        verify(transactionRepo, never())
                .save(any());
    }

    @Test
    void shouldRejectInsufficientFunds() {

        when(cardRepo.findByCardNumber(anyString()))
                .thenReturn(Optional.of(card));

        when(merchantRepo.findByMerchantCode(anyString()))
                .thenReturn(Optional.of(merchant));

        when(fraudService.isFraudulent(any(), any(), any()))
                .thenReturn(false);

        when(issuingBankService.authorize(any(), any()))
                .thenReturn(
                        new BankAuthorizationResponse(
                                false,
                                null,
                                DeclineReason.INSUFFICIENT_FUNDS
                        )
                );

        PaymentResponse response =
                paymentService.authorizePayment(request);

        assertFalse(response.isApproved());

        assertEquals(
                DeclineReason.INSUFFICIENT_FUNDS,
                response.getDeclineReason()
        );

        verify(transactionRepo, times(1))
                .save(any(Transaction.class));
    }
}