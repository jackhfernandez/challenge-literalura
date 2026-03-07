package com.fernandez.literalura_backend.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record AuthorData(
		@JsonAlias("title") String name,
		@JsonAlias("birth_year") Integer birtYear,
		@JsonAlias("death_year") Integer deathYear
	) {
}
