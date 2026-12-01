package com.efacture.customerservice.data;

import com.efacture.customerservice.entity.Customer;
import com.efacture.customerservice.repository.CustomerRepository;
import lombok.AllArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
@AllArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final CustomerRepository customerRepository;

    @Override
    public void run(String... args) throws Exception {

        if (customerRepository.count() == 0) {

            customerRepository.saveAll(
                    List.of(
                            Customer.builder()
                                    .name("Driouch")
                                    .email("an.driouch@gmail.com")
                                    .build(),

                            Customer.builder()
                                    .name("Saif")
                                    .email("yf.saif@gmail.com")
                                    .build(),

                            Customer.builder()
                                    .name("Benali")
                                    .email("ah.benali@gmail.com")
                                    .build(),

                            Customer.builder()
                                    .name("Kebbaj")
                                    .email("sar.kebbaj@gmail.com")
                                    .build(),

                            Customer.builder()
                                    .name("Houda")
                                    .email("hd.kebbaj@gmail.com")
                                    .build()
                    )
            );
        }
    }
}
