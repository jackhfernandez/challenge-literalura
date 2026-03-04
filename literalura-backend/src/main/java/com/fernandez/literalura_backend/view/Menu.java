package com.fernandez.literalura_backend.view;

import java.awt.print.Book;
import java.util.Scanner;

import com.fernandez.literalura_backend.model.BookData;
import com.fernandez.literalura_backend.model.Results;
import com.fernandez.literalura_backend.service.ApiConsumer;
import com.fernandez.literalura_backend.service.DataConverter;

public class Menu {

	private static final String URL_BASE = "https://gutendex.com/books/";
	private ApiConsumer consumer = new ApiConsumer();
	private DataConverter converter = new DataConverter();
	private Scanner sc = new Scanner(System.in);
	private String json;
	
	private String menu = """
					\n----------------
					Choose option:
					1. find book by title
					
			""";
	
	private void showMenu() {
		System.out.println(menu);
	}
	
	public void run() {
		showMenu();
		var option = Integer.parseInt(sc.nextLine());
		switch (option) {
		case 1:
			findBookByTitle();
			break;
		default: 
			System.out.println("Invalid option");
			break;
		}
	}

	private void findBookByTitle() {
		System.out.print("Enter title: ");
		String title = sc.nextLine();
		json = consumer.getData(URL_BASE + "?search=" + title.replace(" ", "+"));
		//System.out.println(json);
		BookData bookData = getBookData(title);
		System.out.println(bookData);
	}

	private BookData getBookData(String title) {
		Results data = converter.getData(json, Results.class);
		return data.bookDataList().stream()
				.filter(book -> book.title().toUpperCase().contains(title.toUpperCase()))
				.findFirst().orElse(null); 
	}
}
