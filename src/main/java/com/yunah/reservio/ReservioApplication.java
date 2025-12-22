package com.yunah.reservio;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@EntityScan(basePackages = "com.yunah.reservio.entities.*")
@SpringBootApplication
public class ReservioApplication {

	public static void main(String[] args) {
		SpringApplication.run(ReservioApplication.class, args);
	}

}
