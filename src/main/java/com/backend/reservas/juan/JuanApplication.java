package com.backend.reservas.juan;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class JuanApplication {
	public static void main(String[] args) {
		SpringApplication.run(JuanApplication.class, args);
	}

}
