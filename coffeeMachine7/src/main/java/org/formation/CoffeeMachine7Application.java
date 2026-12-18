package org.formation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class CoffeeMachine7Application {

    public static void main(String[] args) {
        SpringApplication.run(CoffeeMachine7Application.class, args);
    }

}
