package com.cs.customException;

public class InvalidEmployeeIdException extends RuntimeException {
	
	public InvalidEmployeeIdException() {
		super();
	}
	
	public InvalidEmployeeIdException(String msg) {
		super(msg);
	}
	

}
