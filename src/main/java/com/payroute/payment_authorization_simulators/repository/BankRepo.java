package com.payroute.payment_authorization_simulators.repository;

import com.payroute.payment_authorization_simulators.entity.Bank;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BankRepo extends JpaRepository<Bank, Long> {

    Optional<Bank> findByBankCode(String bankCode);

}