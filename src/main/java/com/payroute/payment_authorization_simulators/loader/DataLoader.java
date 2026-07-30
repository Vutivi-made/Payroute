package com.payroute.payment_authorization_simulators.loader;

import com.payroute.payment_authorization_simulators.entity.*;
import com.payroute.payment_authorization_simulators.enums.CardStatus;
import com.payroute.payment_authorization_simulators.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class DataLoader {
    @Bean
    CommandLineRunner loadData(
            BankRepo bankRepo,
            CustomerRepo customerRepo,
            CardRepo cardRepo,
            MerchantRepo merchantRepo
    ) {

        return args -> {

            // Don't load sample data twice
            if (bankRepo.findByBankCode("FNB001").isPresent()) {
                System.out.println("Sample data already exists. Skipping DataLoader.");
                return;
            }

            Bank fnb = new Bank(
                    null,
                    "First National Bank",
                    "FNB001",
                    "South Africa"
            );

            bankRepo.save(fnb);

            Customer customer = new Customer(
                    null,
                    "John",
                    "Mokoena",
                    "john@test.com",
                    "0821234567"
            );

            customerRepo.save(customer);

            Card card = new Card(
                    null,
                    "4111111111111111",
                    "John Mokoena",
                    12,
                    2028,
                    "123",
                    new BigDecimal("50000"),
                    CardStatus.ACTIVE,
                    new BigDecimal("10000"),
                    customer,
                    fnb
            );

            cardRepo.save(card);

            Merchant merchant = new Merchant(
                    null,
                    "Woolworths",
                    "RETAIL",
                    "South Africa",
                    "WOOL001"
            );

            merchantRepo.save(merchant);

            System.out.println("Sample data loaded successfully.");
        };
    }
}