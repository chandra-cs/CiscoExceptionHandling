package com.cs.demo;

import java.util.Scanner;

public class TryCatchDemo {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Marks: ");
		int mark = sc.nextInt();
		
		
		try {
			
			if(mark<0)
				throw new IllegalArgumentException();
			
			
		}
		catch(Exception e) {
			System.out.println("Marks Should not negative");
			e.printStackTrace();
		}
		
	}

}
