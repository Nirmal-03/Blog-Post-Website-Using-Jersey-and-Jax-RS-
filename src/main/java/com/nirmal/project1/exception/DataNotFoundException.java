package com.nirmal.project1.exception;

public class DataNotFoundException extends RuntimeException{

	private static final long serialVersionUID = 4913144116264431117L;
	public DataNotFoundException(String message) {
		super(message);
	}

}
