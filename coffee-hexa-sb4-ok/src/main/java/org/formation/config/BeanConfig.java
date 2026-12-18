package org.formation.config;

import org.formation.application.CoffeeService;
import org.formation.domain.port.in.ManageCoffeeUseCase;
import org.formation.domain.port.out.CoffeeRepositoryPort;
import org.formation.domain.port.out.TransactionRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    ManageCoffeeUseCase manageCoffeeUseCase(TransactionRunner transaction,
                                            CoffeeRepositoryPort repository){
        return new CoffeeService(transaction, repository);
    }
}
