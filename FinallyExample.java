package com.codegnan.exceptions;

public class FinallyExample {

	public static void main(String[] args) {
		try {
			System.out.println("In try block");
			int result=10/2;
			System.out.println("result:"+result);
		}catch(ArithmeticException e) {
			System.out.println("in catch block");
		}finally {
			System.out.println("In finally Block.This always excutes.");
		}
		System.out.println("after try-catch-finally");
	}

}
