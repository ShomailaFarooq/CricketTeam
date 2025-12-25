package com.demo.exceptions;

public class TeamNotFormedException extends Exception {

	public TeamNotFormedException() {
		super();
		// TODO Auto-generated constructor stub
	}

	public TeamNotFormedException(String message, Throwable cause, boolean enableSuppression,
			boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
		// TODO Auto-generated constructor stub
	}

	public TeamNotFormedException(String message, Throwable cause) {
		super(message, cause);
		// TODO Auto-generated constructor stub
	}

	public TeamNotFormedException(String message) {
		super("Team Not Formed!");
		// TODO Auto-generated constructor stub
	}

	public TeamNotFormedException(Throwable cause) {
		super(cause);
		// TODO Auto-generated constructor stub
	}
	

}
