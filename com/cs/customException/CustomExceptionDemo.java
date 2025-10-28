package com.cs.customException;

import java.util.Scanner;

public class CustomExceptionDemo {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Employee Id :");
		int id = sc.nextInt();
		
		if(id<0) {
			try {
				throw new InvalidEmployeeIdException("Employee Id cannot be less than 0");
			}
			catch(Exception e) {
				e.printStackTrace();
			}
			
		}
		else {
			System.out.println("Employee Details Are : Name :Chandrasekhar, BU : Collaboration ");
		}
		
		
		System.out.print("Enter Student Marks : ");
		int mark = sc.nextInt();
		if(mark<0 || mark >100) {
			
			try {
				throw new InvalidMarksException("Marks Range Must Between Range [0-100]");
			}
			catch(Exception e) {
				e.printStackTrace();
			}
			
		}else {
			System.out.println("Mark Is :"+mark);
		}
		
	}

}
