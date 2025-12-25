package com.demo.exceptions;

public class PlayerAlreadyExistsException extends Exception {
	
	public PlayerAlreadyExistsException(){
		super("Player Already Exists");
	}

	public PlayerAlreadyExistsException(String message, Throwable cause, boolean enableSuppression,
			boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
		// TODO Auto-generated constructor stub
	}

	public PlayerAlreadyExistsException(String message, Throwable cause) {
		super(message, cause);
		// TODO Auto-generated constructor stub
	}

	public PlayerAlreadyExistsException(String message) {
		super(message);
		// TODO Auto-generated constructor stub
	}

	public PlayerAlreadyExistsException(Throwable cause) {
		super(cause);
		// TODO Auto-generated constructor stub
	}

}
