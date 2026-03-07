package com.fernandez.literalura_backend.model;

public enum Language {
	es("es", "español"),
	en("en", "inglés"),
	fr("fr", "francés"),
	pt("pt", "portugués");
	
	private String languageApi;
	private String languageName;
	
	Language(String languageApi, String languageName) {
		this.languageApi = languageApi;
		this.languageName = languageName;
	}
	
	public static Language fromString(String text) {
		for (Language l : Language.values()) {
			if (l.languageApi.equalsIgnoreCase(text) || l.languageName.equalsIgnoreCase(text)) {
				return l;
			}
		}
		return null;
	}
	
	public String getForPrint() {
		return languageApi + " - " + languageName;
	}
}
