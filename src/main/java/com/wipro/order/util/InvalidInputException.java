package com.wipro.order.util;

public class InvalidInputException extends Exception {
	String message = "";

	public InvalidInputException(String message) {
		super();
		this.message = message;
	}

	@Override
	public String toString() {
		return "InvalidInputException [message=" + message + "]";
	}
	
}
