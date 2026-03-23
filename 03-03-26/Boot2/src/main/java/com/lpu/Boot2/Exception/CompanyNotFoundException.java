package com.lpu.Boot2.Exception;

public class CompanyNotFoundException extends RuntimeException{
	
	public CompanyNotFoundException(String message)
	{
		super(message);
	}
}
