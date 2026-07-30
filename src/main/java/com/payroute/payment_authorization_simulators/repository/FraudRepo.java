package com.payroute.payment_authorization_simulators.repository;


import com.payroute.payment_authorization_simulators.entity.FraudAlert;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FraudRepo extends JpaRepository<FraudAlert,Long> {
}