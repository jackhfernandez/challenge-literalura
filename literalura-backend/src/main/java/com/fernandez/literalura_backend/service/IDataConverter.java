package com.fernandez.literalura_backend.service;

public interface IDataConverter {

	<T> T getData(String json, Class<T> classType);
}
