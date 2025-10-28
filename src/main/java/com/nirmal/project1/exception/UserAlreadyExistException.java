package com.nirmal.project1.exception;

public class UserAlreadyExistException extends RuntimeException{

	private static final long serialVersionUID = -7089043274368086839L;
	public UserAlreadyExistException(String message) {
		super(message);
	}

}
