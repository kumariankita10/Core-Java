package com.practice;

public class InvalidAgeException extends Exception {
      private String str;
	public InvalidAgeException(String str) {
		super(str);
		this.str=str;
	}

	
	
	

}
