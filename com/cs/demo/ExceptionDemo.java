package com.cs.demo;

public class ExceptionDemo {
	
	public static void main(String[] args) {
		
		try {
			int value = 10/0;
		}
		catch(ArithmeticException e) {
			System.out.println("Number can not be divisible by 0");
		}
		
	}

}
