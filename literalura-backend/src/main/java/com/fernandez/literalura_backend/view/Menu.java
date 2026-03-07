package com.fernandez.literalura_backend.view;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import com.fernandez.literalura_backend.model.Author;
import com.fernandez.literalura_backend.model.Book;
import com.fernandez.literalura_backend.model.BookData;
import com.fernandez.literalura_backend.model.Language;
import com.fernandez.literalura_backend.model.Results;
import com.fernandez.literalura_backend.repository.AuthorRepository;
import com.fernandez.literalura_backend.repository.BookRepository;
import com.fernandez.literalura_backend.service.ApiConsumer;
import com.fernandez.literalura_backend.service.DataConverter;

public class Menu {

	private static final String URL_BASE = "https://gutendex.com/books/";
	private static final String SEARCH_PARAM = "?search=";
	private final ApiConsumer consumer = new ApiConsumer();
	private final DataConverter converter = new DataConverter();
	private final Scanner sc = new Scanner(System.in);
	private final BookRepository bookRepository;
	private final AuthorRepository authorRepository;

	public Menu(BookRepository bookRepository, AuthorRepository authorRepository) {
		this.bookRepository = bookRepository;
		this.authorRepository = authorRepository;
	}

	private void showMenu() {
		String menu = """
				\n──────────────────────────────────
				Bienvenido a Libreria Fernandez 				
				1. Buscar libro por titulo
				2. Listar libros registrados
				3. Listar autores registrados
				4. Listar autores vivos en determinado año
				5. Listar libros por idioma
				6. Top 5 descargas
				0. Salir\n
				Elige una opción:
				""";
		System.out.println(menu);
	}

	public void run() {
		int option = -1;

		do {
			showMenu();

			try {
				String input = sc.nextLine().trim();
				if (input.isEmpty()) continue;
				option = Integer.parseInt(input);
				
				switch (option) {
					case 1 -> buscarLibroPorTitulo();					
					case 2 -> listarLibrosRegistrados();					
					case 3 -> listrarAutoresRegistrados();					
					case 4 -> listarAutoresVivosPorAnio();					
					case 5 -> listarLibrosPorIdioma();
					case 6 -> listarTop5Descargas();
					case 0 -> System.out.println("Saliendo...\nGracias por usar la aplicacion!");
					default -> System.out.println("Opcion invalida. Ingrese un numero entre 0 y 6");				
				}
				
			} catch (NumberFormatException e) {
				System.out.println("Ingrese un numero entre 0 y 6");
			} catch (Exception e) {
				System.out.println("Error inesperado: " + e.getLocalizedMessage());
			}
		} while (option != 0);
	}

	// Case 1 --------------------------------------
	private void buscarLibroPorTitulo() {
		System.out.println("Ingrese el titulo del libro: ");
		String title = sc.nextLine().trim();
		
		Optional<Book> libroExistente = bookRepository.findByTitleIgnoreCase(title);
		if (libroExistente.isPresent()) {
			System.out.println("El libro ya esta registrado");
			printBook(libroExistente.get());
			return;
		}
		
		Optional<BookData> bookData = fetchBookFromApi(title);
		if (bookData.isEmpty()) {
			System.out.println("Libro no encontrado en la API");
			return;
		}
		
		Book book = buildAndSaveBook(bookData.get());
		System.out.println("Libro guardado exitosamente");
		printBook(book);
	}
	
	private Optional<BookData> fetchBookFromApi(String title) {
		try {
			String url = URL_BASE + SEARCH_PARAM + title.replace(" ", "+");
			String json = consumer.getData(url);
			Results results = converter.getData(json, Results.class);
			
			if (results == null || results.bookDataList() == null || results.bookDataList().isEmpty()) {
				return Optional.empty();
			}
			
			return results.bookDataList().stream()
					.filter(b -> b.title().toUpperCase().contains(title.toUpperCase()))
					.findFirst();
		} catch (Exception e) {
			System.out.println("Error al conectar con la API: " + e.getMessage());
			return Optional.empty();
		}
	}
	
	private Book buildAndSaveBook(BookData bookData) {
		Book book = new Book(bookData);
		
		Author author = bookData.author().stream()
				.findFirst()
				.map(authorData -> authorRepository.findByNameIgnoreCase(authorData.name())
						.orElseGet(() -> authorRepository.save(new Author(authorData))))
				.orElse(null);
		book.setAuthor(author);
		
		return bookRepository.save(book);
	}

	// Caso 2 --------------------------------------
	private void listarLibrosRegistrados() {
		List<Book> books = bookRepository.findAll();
		
		if (books.isEmpty()) {
			System.out.println("No hay libros registrados");
			return;
		}
		
		System.out.println("\n--- Libros registrados ---");
		books.forEach(this::printBook);		
	}
	
	// Case 3 ---------------------------------------
	private void listrarAutoresRegistrados() {
		List<Author> authors = authorRepository.findAll();
		
		if (authors.isEmpty()) {
			System.out.println("No hay autores registrados");
			return;
		}
		
		System.out.println("\n --- Autores registrados ---");
		authors.forEach(this::printAuthor);
	}
	
	// case 4 --------------------------------------
	private void listarAutoresVivosPorAnio() {
		System.out.println("Ingrese el año: ");
		
		try {
			int year = Integer.parseInt(sc.nextLine().trim());
			List<Author> authors = authorRepository.findAuthorsAliveInYear(year);
			
			if (authors.isEmpty()) {
				System.out.println("No se encontraron autores vivos en el año " + year);
				return;
			}
			
			System.out.println("\n --- Autores vivos en " + year + " ---");
			authors.forEach(this::printAuthor);
		} catch (NumberFormatException e) {
			System.out.println("Ingrese un año valido");
		}
	}
	
	// case 5 --------------------------------------
	private void listarLibrosPorIdioma() {
		System.out.println(""" 
				es - español
				en - inglés
				fr - francés
				pt - portugués				
				Ingrese el idioma:
				""");
		String input = sc.nextLine().trim().toLowerCase();
		Language language = Language.fromString(input);
		
		if (language == null) {
			System.out.println("Idioma no reconocido: " + input);
			return;
		}
		
		List<Book> books = bookRepository.findByLanguage(language);
		
		if (books.isEmpty()) {
			System.out.println("No hay libros registrados en ese idioma");
			return;
		}
		
		System.out.println("\n --- Libros en " + language + " ---");
		books.forEach(this::printBook);
	}
	
	// case 6 --------------------------------------
	private void listarTop5Descargas() {
		List<Book> top5 = bookRepository.findTop5ByOrderByDownloadCountDesc();
		
		if (top5.isEmpty()) {
			System.out.println("No hay libros registrados");
			return;
		}
		
		System.out.println("\n --- Top 5 libros mas descargados ---");
		System.out.println("──────────────────────────────────");
		
		for (int i = 0; i < top5.size(); i++) {
			Book book = top5.get(i);
			System.out.printf("# %d - %s%n", i+1, book.getTitle() + " - Descargas: " + book.getDownloadCount());
		}
	}

	// Helpers para mostrar
	private void printBook(Book book) {
		System.out.println("──────────────────────────────────");
		System.out.println("Titulo: " + book.getTitle());
		System.out.println("Autor: " + (book.getAuthor() != null ? book.getAuthor().getName() : "Desconocido"));
		System.out.println("Idioma: " + book.getLanguage());
		System.out.println("Descargas: " + book.getDownloadCount());
	}
	
	private void printAuthor(Author author) {
		System.out.println("──────────────────────────────────");
		System.out.println("Nombre: " + author.getName());
		System.out.println("Nacimiento: " + author.getBirthYear());
		System.out.println("Fallecimiento: " + (author.getDeathYear() != null ? author.getDeathYear() : "Vivo/Sin dato"));
		System.out.println("Libros: " + author.getBooks().stream().map(Book::getTitle).toList());
	}
}
