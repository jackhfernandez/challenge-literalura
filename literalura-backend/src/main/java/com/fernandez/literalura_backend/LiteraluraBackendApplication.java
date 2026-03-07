package com.fernandez.literalura_backend;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.fernandez.literalura_backend.repository.AuthorRepository;
import com.fernandez.literalura_backend.repository.BookRepository;
import com.fernandez.literalura_backend.view.Menu;

@SpringBootApplication
public class LiteraluraBackendApplication implements CommandLineRunner {
	
	@Autowired
	private BookRepository bookRepository;
	
	@Autowired
	private AuthorRepository authorRepository;

	public static void main(String[] args) {
		SpringApplication.run(LiteraluraBackendApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Menu menu = new Menu(bookRepository, authorRepository);
		menu.run();
	}
}
