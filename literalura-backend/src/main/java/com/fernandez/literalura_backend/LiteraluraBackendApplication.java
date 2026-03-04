package com.fernandez.literalura_backend;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.fernandez.literalura_backend.view.Menu;

@SpringBootApplication
public class LiteraluraBackendApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(LiteraluraBackendApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Menu menu = new Menu();
		menu.run();
	}
}
