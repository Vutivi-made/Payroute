package com.payroute.payment_authorization_simulators.repository;


import com.payroute.payment_authorization_simulators.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepo extends JpaRepository<Transaction,Long> {
}