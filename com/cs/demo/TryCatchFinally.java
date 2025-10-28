package com.cs.demo;

public class TryCatchFinally {
	
	public static void main(String[] args) {
		
		try {
			int result = 10/0;
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		finally {
			System.out.println("Finally Block Executed");
		}
		
	}

}
