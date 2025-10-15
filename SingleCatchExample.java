package com.codegnan.exceptions;

public class SingleCatchExample {

	public static void main(String[] args) {
		try {
			String text=null;
			int length=text.length();
			}catch(NullPointerException e) {
				System.out.println("Error:trying to use a null reference");
				System.out.println("Exception message:"+e.getMessage());
				
			}

	}

}
