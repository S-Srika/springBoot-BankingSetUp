package com.company.indianVOne;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = "com.company.indianVOne")
@EnableJpaRepositories(basePackages = "com.company.indianVOne")
@EntityScan(basePackages = "com.company.indianVOne")
public class IndianVOneApplication {

	public static void main(String[] args) {
		SpringApplication.run(IndianVOneApplication.class, args);
	}

}
