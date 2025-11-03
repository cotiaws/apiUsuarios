package br.com.cotiinformatica.handlers;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ValidationErrorHandler {

	//capturar erros de valifação gerados pelo @Valid
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<List<String>> handle(MethodArgumentNotValidException e) {
		
		//Pegar as mensagens de erro de validação geradas pela biblioteca
		var mensagens = e.getBindingResult()
					.getFieldErrors()
					.stream()
					.map(error -> error.getDefaultMessage())
					.collect(Collectors.toList());
		
		//Retorna os erros
		return ResponseEntity.status(400).body(mensagens);
	}
}
