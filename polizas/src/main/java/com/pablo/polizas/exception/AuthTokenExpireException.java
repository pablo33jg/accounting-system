package com.pablo.polizas.exception;

public class AuthTokenExpireException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public AuthTokenExpireException(String mensaje, Throwable causa){
		super(mensaje, causa);
	}
	
	public AuthTokenExpireException(String mensaje){
		super(mensaje);
	}
}
