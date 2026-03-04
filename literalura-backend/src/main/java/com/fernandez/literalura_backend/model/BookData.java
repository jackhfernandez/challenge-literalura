package com.fernandez.literalura_backend.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record BookData(
		@JsonAlias("title") String title,
		@JsonAlias("authors") List<AuthorData> author,
		@JsonAlias("languages") List<String> languages,
		@JsonAlias("download_count") Double downloadCount
	) {
}
