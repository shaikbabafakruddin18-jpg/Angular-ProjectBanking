package com.multisense;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class MultisenseApplication {

	public static void main(String[] args) {
		SpringApplication.run(MultisenseApplication.class, args);
	}

}
