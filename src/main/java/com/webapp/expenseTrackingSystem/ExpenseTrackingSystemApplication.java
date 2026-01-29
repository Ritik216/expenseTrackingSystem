package com.webapp.expenseTrackingSystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EnableJpaRepositories(basePackages = "com.webapp.expenseTrackingSystem.repository")
@EntityScan(basePackages = "com.webapp.expenseTrackingSystem.entities")
//@ComponentScan(basePackages = "com.other")
@SpringBootApplication
public class ExpenseTrackingSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(ExpenseTrackingSystemApplication.class, args);
	}

}
