package com.cs.customException;

public class InvalidMarksException extends RuntimeException {
	
	public InvalidMarksException() {
		super();
	}
	
	public InvalidMarksException(String msg) {
		super(msg);
	}

}
