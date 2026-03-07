package com.fernandez.literalura_backend.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.fernandez.literalura_backend.model.Book;
import com.fernandez.literalura_backend.model.Language;

public interface BookRepository extends JpaRepository<Book, Long> {
	
	Optional<com.fernandez.literalura_backend.model.Book> findByTitleIgnoreCase(String title);
	
	List<Book> findByLanguage(Language language);
	
	@Query("""
			SELECT b FROM Book b
			ORDER BY b.downloadCount
			DESC LIMIT 5
			""")
	List<Book> findTop5ByOrderByDownloadCountDesc();
}
