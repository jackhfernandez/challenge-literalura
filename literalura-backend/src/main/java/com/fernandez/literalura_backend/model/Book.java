package com.fernandez.literalura_backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "books")
public class Book {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(unique = true)
	private String title;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "author_id")
	private Author author;
	
	@Enumerated(EnumType.STRING)
	private Language language;
	
	private Long downloadCount;
	
	public Book() {}
	
	public Book(BookData bookData) {
		this.title = bookData.title();
		this.author = bookData.author().stream().findFirst().map(Author::new).orElse(null);
		this.language = bookData.languages().stream().findFirst().map(Language::fromString).orElse(null);
		this.downloadCount = bookData.downloadCount().longValue();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public Author getAuthor() {
		return author;
	}

	public void setAuthor(Author author) {
		this.author = author;
	}

	public Language getLanguage() {
		return language;
	}

	public void setLanguage(Language language) {
		this.language = language;
	}

	public Long getDownloadCount() {
		return downloadCount;
	}

	public void setDownloadCount(Long downloadCount) {
		this.downloadCount = downloadCount;
	}
}
