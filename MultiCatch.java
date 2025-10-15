package com.codegnan.exceptions;

public class MultiCatch {

	public static void main(String[] args) {
		try {
			int[]numbers= {1,2,3};
			int index=numbers[5];
			int result=10/0;
			String text=null;
			int lenght=text.length();
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Array Index Error :"+e.getMessage());
		}catch(ArithmeticException e) {
			System.out.println("Arithemtic Error:"+e.getMessage());
		}catch(NullPointerException e) {
			System.out.println("Null Point Error:"+e.getMessage());
		}catch(Exception e) {
			System.out.println("General Error:"+e.getMessage());
		}

	}

}
