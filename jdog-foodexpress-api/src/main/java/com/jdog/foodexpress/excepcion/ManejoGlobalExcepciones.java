package com.jdog.foodexpress.excepcion;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.OffsetDateTime;
import java.util.Map;

@RestControllerAdvice
public class ManejoGlobalExcepciones {
  @ExceptionHandler(RecursoNoEncontradoException.class)
  public ResponseEntity<?> noEncontrado(RecursoNoEncontradoException ex){
    return ResponseEntity.status(HttpStatus.NOT_FOUND)
      .body(Map.of("timestamp", OffsetDateTime.now(), "error", ex.getMessage()));
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<?> general(Exception ex){
    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
      .body(Map.of("timestamp", OffsetDateTime.now(), "error", ex.getMessage()));
  }
}
