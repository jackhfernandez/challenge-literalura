package com.fernandez.literalura_backend;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LiteraluraBackendApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(LiteraluraBackendApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("Hola mundo cruel");
	}
}
