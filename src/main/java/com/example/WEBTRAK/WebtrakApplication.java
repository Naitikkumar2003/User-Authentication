package com.example.WEBTRAK;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class WebtrakApplication {

	public static void main(String[] args) {

		SpringApplication.run(WebtrakApplication.class, args);

	}

}
