package com.andrey.kairosapi.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, String>> handleJsonError() {
        return ResponseEntity.badRequest()
                .body(Map.of("erro", "Inválido. Utilize apenas números e ponto para valores decimais."));
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationError(
            MethodArgumentNotValidException ex) {
        Map<String, String> erros = ex.getBindingResult()
        .getFieldErrors()
        .stream()
        .collect(Collectors.toMap(
                FieldError::getField,
                FieldError::getDefaultMessage
        ));

    return ResponseEntity.badRequest().body(erros);
    }

}
