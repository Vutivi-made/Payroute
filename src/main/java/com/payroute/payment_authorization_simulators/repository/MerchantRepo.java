package com.payroute.payment_authorization_simulators.repository;

import com.payroute.payment_authorization_simulators.entity.Merchant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MerchantRepo extends JpaRepository<Merchant,Long> {
    Optional<Merchant> findByMerchantCode(String merchantCode);
}