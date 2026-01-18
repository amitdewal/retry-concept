package com.ecommerce.eurekaa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.retry.annotation.EnableRetry;
@EnableRetry
@SpringBootApplication
public class EurekaaApplication {

	public static void main(String[] args) {
		SpringApplication.run(EurekaaApplication.class, args);
	}

}
