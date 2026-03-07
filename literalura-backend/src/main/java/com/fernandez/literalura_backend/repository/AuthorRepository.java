package com.fernandez.literalura_backend.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.fernandez.literalura_backend.model.Author;

public interface AuthorRepository extends JpaRepository<Author, Long>{

	Optional<Author> findByNameIgnoreCase(String name);
	
	@Query("""
			SELECT a FROM
			Author a WHERE a.birthYear <= :year
			AND
			(a.deathYear IS NULL OR a.deathYear >= :year)""")
	List<Author> findAuthorsAliveInYear(@Param("year") Integer year);
}
