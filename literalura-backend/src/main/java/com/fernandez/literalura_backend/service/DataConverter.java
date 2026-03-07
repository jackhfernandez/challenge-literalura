package com.fernandez.literalura_backend.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DataConverter implements IDataConverter {

	public ObjectMapper mapper = new ObjectMapper();

	@Override
	public <T> T getData(String json, Class<T> classType) {
		try {
			return mapper.readValue(json, classType);
		} catch (JsonProcessingException e) {
			throw new RuntimeException("Error al convertir los datos a json" + e.getMessage());
		}
	}
}
