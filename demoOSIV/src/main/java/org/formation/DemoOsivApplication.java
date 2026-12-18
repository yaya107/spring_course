package org.formation;

import org.formation.service.SimpleService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class DemoOsivApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(DemoOsivApplication.class, args);
		SimpleService service = context.getBean(SimpleService.class);
		
		service.create();
		service.fetch();
		
	}

}
