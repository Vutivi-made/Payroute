package com.payroute.payment_authorization_simulators.repository;

import com.payroute.payment_authorization_simulators.entity.Card;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CardRepo extends JpaRepository<Card,Long> {
    Optional<Card> findByCardNumber(String cardNumber);
}