package com.codegnan.exceptions;

public class BasicTryExample {

	public static void main(String[] args) {
		try {
		System.out.println("line-1");
		int result = 10/0;
		System.out.println("line-2");

		}catch(Exception e) {
			System.out.println("Exception caught division by zero");
		}
		System.out.println("programm ends normally");
		
	}

}
