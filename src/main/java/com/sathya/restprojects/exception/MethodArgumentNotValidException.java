package com.sathya.restprojects.exception;

public class MethodArgumentNotValidException extends RuntimeException
{
	public MethodArgumentNotValidException(String message)
	{
		super(message);
	}
}
