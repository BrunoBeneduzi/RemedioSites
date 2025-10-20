package com.bruno.lembreteDeRemedios.Exception;

public class EmailJaExisteException extends RuntimeException{

	
	public EmailJaExisteException(String mensagem) {
		super(mensagem);
	}
}