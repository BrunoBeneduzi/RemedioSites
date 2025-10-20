package com.bruno.lembreteDeRemedios.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice//ele pega as exception que gerou no codigo e trata daqui, sem precisar botar um try catch no local que vai gerar o erro
public class GlobalExceptionHandler {
	
	@ExceptionHandler(EmailJaExisteException.class)
	
	public ResponseEntity<String> emailJaExisteException(EmailJaExisteException e){
		return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
	}
}